package com.krakedev.doctores.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krakedev.doctores.entity.Receta;

public interface RecetaRepository extends JpaRepository<Receta, Long> {

    Optional<Receta> findByIdReceta(Long idReceta);

    List<Receta> findAll();

}

