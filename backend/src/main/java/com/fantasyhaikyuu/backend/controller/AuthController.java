package com.fantasyhaikyuu.backend.controller;

import com.fantasyhaikyuu.backend.model.Usuario;
import com.fantasyhaikyuu.backend.repository.UsuarioRepository;
import com.fantasyhaikyuu.backend.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UsuarioRepository usuarioRepository,
                          PasswordEncoder passwordEncoder,
                          JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registro(@RequestBody Map<String, String> body) {
        String nombre = body.get("nombre");
        String email = body.get("email");
        String password = body.get("password");

        if (nombre == null || email == null || password == null || password.length() < 8) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Nombre, email y contrasena (min. 8 caracteres) son obligatorios"));
        }

        if (usuarioRepository.existsByEmail(email)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "Ya existe un usuario con ese email"));
        }

        Usuario nuevo = new Usuario();
        nuevo.setNombre(nombre);
        nuevo.setEmail(email);
        nuevo.setPasswordHash(passwordEncoder.encode(password));
        nuevo.setRol("USER");
        usuarioRepository.save(nuevo);

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("id", nuevo.getId());
        respuesta.put("nombre", nuevo.getNombre());
        respuesta.put("email", nuevo.getEmail());
        respuesta.put("rol", nuevo.getRol());
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        Optional<Usuario> opt = usuarioRepository.findByEmail(email);
        if (opt.isEmpty() || !passwordEncoder.matches(password, opt.get().getPasswordHash())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Email o contrasena incorrectos"));
        }

        Usuario usuario = opt.get();
        String token = jwtService.generarToken(usuario.getId(), usuario.getEmail(), usuario.getRol());

        Map<String, Object> userMap = new HashMap<>();
        userMap.put("id", usuario.getId());
        userMap.put("nombre", usuario.getNombre());
        userMap.put("email", usuario.getEmail());
        userMap.put("rol", usuario.getRol());

        return ResponseEntity.ok(Map.of("token", token, "usuario", userMap));
    }

    @GetMapping("/yo")
    public ResponseEntity<?> yo(Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Debes iniciar sesion"));
        }

        Optional<Usuario> opt = usuarioRepository.findByEmail(authentication.getName());
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Usuario no encontrado"));
        }

        Usuario usuario = opt.get();
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("id", usuario.getId());
        userMap.put("nombre", usuario.getNombre());
        userMap.put("email", usuario.getEmail());
        userMap.put("rol", usuario.getRol());
        return ResponseEntity.ok(userMap);
    }
}