package com.krakedev.doctores.service;

import java.util.List;
import java.util.Optional;

import com.krakedev.doctores.entity.Receta;

public interface RecetaService {
    Receta crearReceta(Receta receta);
    List<Receta> listarRecetas();
    Optional<Receta> buscarPorId(Long idReceta);
    Receta actualizarReceta(Long idReceta, Receta receta);
    void eliminarReceta(Long idReceta);
}

