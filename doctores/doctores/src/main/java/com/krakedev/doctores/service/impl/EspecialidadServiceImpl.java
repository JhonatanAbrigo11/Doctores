package com.krakedev.doctores.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.krakedev.doctores.entity.Especialidad;
import com.krakedev.doctores.repository.EspecialidadRepository;
import com.krakedev.doctores.service.EspecialidadService;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Service
@RequiredArgsConstructor
public class EspecialidadServiceImpl implements EspecialidadService {

    private final EspecialidadRepository especialidadRepository;

    @Override
    public Especialidad crearEspecialidad(Especialidad especialidad) {
        return especialidadRepository.save(especialidad);
    }

    @Override
    public List<Especialidad> listarEspecialidades() {
        return especialidadRepository.findAll();
    }

    @Override
    public Optional<Especialidad> buscarPorId(Long idEspecialidad) {
        return especialidadRepository.findByIdEspecialidad(idEspecialidad);
    }

    @Override
    public Optional<Especialidad> buscarPorNombre(String nombreEspecialidad) {
        return especialidadRepository.findByNombreEspecialidad(nombreEspecialidad);
    }

    @Override
    @SneakyThrows
    public Especialidad actualizarEspecialidad(Long idEspecialidad, Especialidad especialidad) {
        Especialidad especialidadExistente = especialidadRepository.findByIdEspecialidad(idEspecialidad)
                .orElseThrow(() -> new Exception("Especialidad no encontrada con id: " + idEspecialidad));

        especialidadExistente.setNombreEspecialidad(especialidad.getNombreEspecialidad());

        return especialidadRepository.save(especialidadExistente);
    }

    @Override
    @SneakyThrows
    public void eliminarEspecialidad(Long idEspecialidad) {
        especialidadRepository.findByIdEspecialidad(idEspecialidad)
                .orElseThrow(() -> new Exception("Especialidad no encontrada con id: " + idEspecialidad));
        
        especialidadRepository.deleteById(idEspecialidad);
    }

}

