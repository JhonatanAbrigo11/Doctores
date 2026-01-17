package com.krakedev.doctores.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.krakedev.doctores.entity.Receta;
import com.krakedev.doctores.repository.RecetaRepository;
import com.krakedev.doctores.service.RecetaService;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Service
@RequiredArgsConstructor
public class RecetaServiceImpl implements RecetaService {

    private final RecetaRepository recetaRepository;

    @Override
    public Receta crearReceta(Receta receta) {
        return recetaRepository.save(receta);
    }

    @Override
    public List<Receta> listarRecetas() {
        return recetaRepository.findAll();
    }

    @Override
    public Optional<Receta> buscarPorId(Long idReceta) {
        return recetaRepository.findByIdReceta(idReceta);
    }

    @Override
    @SneakyThrows
    public Receta actualizarReceta(Long idReceta, Receta receta) {
        Receta recetaExistente = recetaRepository.findByIdReceta(idReceta)
                .orElseThrow(() -> new Exception("Receta no encontrada con id: " + idReceta));

        recetaExistente.setNombreMedicamento(receta.getNombreMedicamento());
        recetaExistente.setIndicaciones(receta.getIndicaciones());
        recetaExistente.setConsulta(receta.getConsulta());

        return recetaRepository.save(recetaExistente);
    }

    @Override
    @SneakyThrows
    public void eliminarReceta(Long idReceta) {
        recetaRepository.findByIdReceta(idReceta)
                .orElseThrow(() -> new Exception("Receta no encontrada con id: " + idReceta));
        
        recetaRepository.deleteById(idReceta);
    }

}

