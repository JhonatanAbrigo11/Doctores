package com.krakedev.doctores.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krakedev.doctores.entity.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    Optional<Paciente> findByIdPaciente(Long idPaciente);

    Optional<Paciente> findByNombrePaciente(String nombrePaciente);

}

