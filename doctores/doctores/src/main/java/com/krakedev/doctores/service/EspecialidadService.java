package com.krakedev.doctores.service;

import java.util.List;
import java.util.Optional;

import com.krakedev.doctores.entity.Especialidad;

public interface EspecialidadService {
    Especialidad crearEspecialidad(Especialidad especialidad);
    List<Especialidad> listarEspecialidades();
    Optional<Especialidad> buscarPorId(Long idEspecialidad);
    Optional<Especialidad> buscarPorNombre(String nombreEspecialidad);
    Especialidad actualizarEspecialidad(Long idEspecialidad, Especialidad especialidad);
    void eliminarEspecialidad(Long idEspecialidad);
}

