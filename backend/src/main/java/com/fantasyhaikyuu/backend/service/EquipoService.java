package com.fantasyhaikyuu.backend.service;

import com.fantasyhaikyuu.backend.exception.RecursoNoEncontradoException;
import com.fantasyhaikyuu.backend.exception.ReglaNegocioException;
import com.fantasyhaikyuu.backend.model.Equipo;
import com.fantasyhaikyuu.backend.repository.EquipoRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class EquipoService {

    private static final BigDecimal PRESUPUESTO_INICIAL = new BigDecimal("10000000.00");
    private static final BigDecimal PRESUPUESTO_MAXIMO = new BigDecimal("15000000.00");

    private final EquipoRepository equipoRepository;

    public EquipoService(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    public List<Equipo> listar() {
        return equipoRepository.findAll();
    }

    public Equipo obtenerPorId(Integer id) {
        Optional<Equipo> encontrado = equipoRepository.findById(id);
        if (encontrado.isEmpty()) {
            throw new RecursoNoEncontradoException("No existe ningun equipo con ID " + id);
        }
        return encontrado.get();
    }

    public Equipo crear(Equipo datos) {
        validarNombre(datos.getNombre());

        if (datos.getIdUsuario() == null || datos.getIdLiga() == null) {
            throw new ReglaNegocioException(
                    "Los campos idUsuario e idLiga son obligatorios", HttpStatus.BAD_REQUEST);
        }

        if (datos.getPresupuesto() == null) {
            datos.setPresupuesto(PRESUPUESTO_INICIAL);
        }
        validarPresupuesto(datos.getPresupuesto());

        if (datos.getPuntos() == null) {
            datos.setPuntos(0);
        }
        if (datos.getPuntos() < 0) {
            throw new ReglaNegocioException(
                    "Los puntos del equipo no pueden ser negativos", HttpStatus.BAD_REQUEST);
        }

        if (equipoRepository.existsByIdUsuarioAndIdLiga(datos.getIdUsuario(), datos.getIdLiga())) {
            throw new ReglaNegocioException(
                    "El usuario ya tiene un equipo registrado en esa liga", HttpStatus.CONFLICT);
        }

        String nombreLimpio = datos.getNombre().trim();
        if (equipoRepository.existsByNombreIgnoreCaseAndIdLiga(nombreLimpio, datos.getIdLiga())) {
            throw new ReglaNegocioException(
                    "Ya existe un equipo con ese nombre en la misma liga", HttpStatus.CONFLICT);
        }

        datos.setIdEquipo(null);
        datos.setNombre(nombreLimpio);
        return equipoRepository.save(datos);
    }

    public Equipo actualizar(Integer id, Equipo datos) {
        Equipo existente = obtenerPorId(id);

        if (datos.getNombre() != null) {
            validarNombre(datos.getNombre());
            String nombreLimpio = datos.getNombre().trim();
            boolean cambiaNombre = !existente.getNombre().equalsIgnoreCase(nombreLimpio);
            if (cambiaNombre && equipoRepository.existsByNombreIgnoreCaseAndIdLiga(nombreLimpio, existente.getIdLiga())) {
                throw new ReglaNegocioException(
                        "Ya existe otro equipo con ese nombre en la misma liga", HttpStatus.CONFLICT);
            }
            existente.setNombre(nombreLimpio);
        }

        if (datos.getPresupuesto() != null) {
            validarPresupuesto(datos.getPresupuesto());
            existente.setPresupuesto(datos.getPresupuesto());
        }

        if (datos.getPuntos() != null) {
            if (datos.getPuntos() < 0) {
                throw new ReglaNegocioException(
                        "Los puntos del equipo no pueden ser negativos", HttpStatus.BAD_REQUEST);
            }
            existente.setPuntos(datos.getPuntos());
        }

        return equipoRepository.save(existente);
    }

    public void borrar(Integer id) {
        if (!equipoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe ningun equipo con ID " + id);
        }
        equipoRepository.deleteById(id);
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ReglaNegocioException(
                    "El nombre del equipo es obligatorio", HttpStatus.BAD_REQUEST);
        }
        int longitud = nombre.trim().length();
        if (longitud < 3 || longitud > 40) {
            throw new ReglaNegocioException(
                    "El nombre del equipo debe tener entre 3 y 40 caracteres", HttpStatus.BAD_REQUEST);
        }
    }

    private void validarPresupuesto(BigDecimal presupuesto) {
        if (presupuesto.compareTo(BigDecimal.ZERO) < 0) {
            throw new ReglaNegocioException(
                    "El presupuesto no puede ser negativo", HttpStatus.BAD_REQUEST);
        }
        if (presupuesto.compareTo(PRESUPUESTO_MAXIMO) > 0) {
            throw new ReglaNegocioException(
                    "El presupuesto no puede superar los 15.000.000,00", HttpStatus.BAD_REQUEST);
        }
    }
}