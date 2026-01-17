package com.krakedev.doctores.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krakedev.doctores.entity.Especialidad;

public interface EspecialidadRepository extends JpaRepository<Especialidad, Long> {

    Optional<Especialidad> findByIdEspecialidad(Long idEspecialidad);

    Optional<Especialidad> findByNombreEspecialidad(String nombreEspecialidad);

    List<Especialidad> findAll();

}

