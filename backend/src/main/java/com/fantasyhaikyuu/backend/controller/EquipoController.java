package com.fantasyhaikyuu.backend.controller;

import com.fantasyhaikyuu.backend.model.Equipo;
import com.fantasyhaikyuu.backend.service.EquipoService;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    private final EquipoService equipoService;

    public EquipoController(EquipoService equipoService) {
        this.equipoService = equipoService;
    }

    @GetMapping
    public ResponseEntity<List<Equipo>> listar() {
        return ResponseEntity.ok(equipoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Integer id) {
        ResponseEntity<?> respuesta;
        Equipo equipo = equipoService.obtenerPorId(id);
        if (equipo != null) {
            respuesta = ResponseEntity.ok(equipo);
        } else {
            respuesta = ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Equipo no encontrado"));
        }
        return respuesta;
    }

    @PostMapping
    public ResponseEntity<Equipo> crear(@RequestBody Equipo equipo) {
        Equipo creado = equipoService.crear(equipo);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Equipo equipo) {
        ResponseEntity<?> respuesta;
        Equipo actualizado = equipoService.actualizar(id, equipo);
        if (actualizado != null) {
            respuesta = ResponseEntity.ok(actualizado);
        } else {
            respuesta = ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Equipo no encontrado"));
        }
        return respuesta;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> borrar(@PathVariable Integer id) {
        ResponseEntity<?> respuesta;
        boolean eliminado = equipoService.borrar(id);
        if (eliminado) {
            respuesta = ResponseEntity.ok(Map.of("mensaje", "Equipo eliminado correctamente"));
        } else {
            respuesta = ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Equipo no encontrado"));
        }
        return respuesta;
    }
}
