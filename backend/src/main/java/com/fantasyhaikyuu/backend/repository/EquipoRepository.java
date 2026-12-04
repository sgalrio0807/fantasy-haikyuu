package com.fantasyhaikyuu.backend.repository;

import com.fantasyhaikyuu.backend.model.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipoRepository extends JpaRepository<Equipo, Integer> {

    boolean existsByIdUsuarioAndIdLiga(Integer idUsuario, Integer idLiga);

    boolean existsByNombreIgnoreCaseAndIdLiga(String nombre, Integer idLiga);
}