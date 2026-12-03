package com.fantasyhaikyuu.backend.service;

import com.fantasyhaikyuu.backend.model.Equipo;
import com.fantasyhaikyuu.backend.repository.EquipoRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class EquipoService {

    private final EquipoRepository equipoRepository;

    public EquipoService(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    public List<Equipo> listar() {
        return equipoRepository.findAll();
    }

    public Equipo obtenerPorId(Integer id) {
        Equipo resultado = null;
        Optional<Equipo> encontrado = equipoRepository.findById(id);
        if (encontrado.isPresent()) {
            resultado = encontrado.get();
        }
        return resultado;
    }

    public Equipo crear(Equipo datos) {
        if (datos.getPresupuesto() == null) {
            datos.setPresupuesto(new BigDecimal("10000000.00"));
        }
        if (datos.getPuntos() == null) {
            datos.setPuntos(0);
        }
        datos.setIdEquipo(null);
        return equipoRepository.save(datos);
    }

    public Equipo actualizar(Integer id, Equipo datos) {
        Equipo resultado = null;
        Optional<Equipo> encontrado = equipoRepository.findById(id);
        if (encontrado.isPresent()) {
            Equipo existente = encontrado.get();
            if (datos.getNombre() != null) {
                existente.setNombre(datos.getNombre());
            }
            if (datos.getPresupuesto() != null) {
                existente.setPresupuesto(datos.getPresupuesto());
            }
            if (datos.getPuntos() != null) {
                existente.setPuntos(datos.getPuntos());
            }
            resultado = equipoRepository.save(existente);
        }
        return resultado;
    }

    public boolean borrar(Integer id) {
        boolean borrado = false;
        if (equipoRepository.existsById(id)) {
            equipoRepository.deleteById(id);
            borrado = true;
        }
        return borrado;
    }
}
