package com.krakedev.doctores.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.krakedev.doctores.entity.Paciente;
import com.krakedev.doctores.repository.PacienteRepository;
import com.krakedev.doctores.service.PacienteService;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Service
@RequiredArgsConstructor
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;

    @Override
    public Paciente crearPaciente(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    @Override
    public List<Paciente> listarPacientes() {
        return pacienteRepository.findAll();
    }

    @Override
    public Optional<Paciente> buscarPorId(Long idPaciente) {
        return pacienteRepository.findByIdPaciente(idPaciente);
    }

    @Override
    public Optional<Paciente> buscarPorNombre(String nombrePaciente) {
        return pacienteRepository.findByNombrePaciente(nombrePaciente);
    }

    @Override
    @SneakyThrows
    public Paciente actualizarPaciente(Long idPaciente, Paciente paciente) {
        Paciente pacienteExistente = pacienteRepository.findByIdPaciente(idPaciente)
                .orElseThrow(() -> new Exception("Paciente no encontrado con id: " + idPaciente));

        pacienteExistente.setNombrePaciente(paciente.getNombrePaciente());
        pacienteExistente.setEdad(paciente.getEdad());
        pacienteExistente.setFecha_nacimiento(paciente.getFecha_nacimiento());

        return pacienteRepository.save(pacienteExistente);
    }

    @Override
    @SneakyThrows
    public void eliminarPaciente(Long idPaciente) {
        pacienteRepository.findByIdPaciente(idPaciente)
                .orElseThrow(() -> new Exception("Paciente no encontrado con id: " + idPaciente));
        
        pacienteRepository.deleteById(idPaciente);
    }

}

