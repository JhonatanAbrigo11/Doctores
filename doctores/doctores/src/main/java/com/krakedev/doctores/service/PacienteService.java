package com.krakedev.doctores.service;

import java.util.List;
import java.util.Optional;

import com.krakedev.doctores.entity.Paciente;

public interface PacienteService {
    Paciente crearPaciente(Paciente paciente);
    List<Paciente> listarPacientes();
    Optional<Paciente> buscarPorId(Long idPaciente);
    Optional<Paciente> buscarPorNombre(String nombrePaciente);
    Paciente actualizarPaciente(Long idPaciente, Paciente paciente);
    void eliminarPaciente(Long idPaciente);
}

