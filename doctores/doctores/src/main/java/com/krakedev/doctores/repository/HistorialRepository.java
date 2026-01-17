package com.krakedev.doctores.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krakedev.doctores.entity.Historial;

public interface HistorialRepository extends JpaRepository<Historial, Long> {

    Optional<Historial> findByIdHistorial(Long idHistorial);

}

