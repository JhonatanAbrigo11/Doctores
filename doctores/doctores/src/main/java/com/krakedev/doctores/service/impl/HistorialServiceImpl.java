package com.krakedev.doctores.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.krakedev.doctores.entity.Historial;
import com.krakedev.doctores.repository.HistorialRepository;
import com.krakedev.doctores.service.HistorialService;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Service
@RequiredArgsConstructor
public class HistorialServiceImpl implements HistorialService {

    private final HistorialRepository historialRepository;

    @Override
    public Historial crearHistorial(Historial historial) {
        return historialRepository.save(historial);
    }

    @Override
    public List<Historial> listarHistoriales() {
        return historialRepository.findAll();
    }

    @Override
    public Optional<Historial> buscarPorId(Long idHistorial) {
        return historialRepository.findByIdHistorial(idHistorial);
    }

    @Override
    @SneakyThrows
    public Historial actualizarHistorial(Long idHistorial, Historial historial) {
        Historial historialExistente = historialRepository.findByIdHistorial(idHistorial)
                .orElseThrow(() -> new Exception("Historial no encontrado con id: " + idHistorial));

        historialExistente.setPaciente(historial.getPaciente());
        historialExistente.setAntecedentes(historial.getAntecedentes());
        historialExistente.setAlergias(historial.getAlergias());

        return historialRepository.save(historialExistente);
    }

    @Override
    @SneakyThrows
    public void eliminarHistorial(Long idHistorial) {
        historialRepository.findByIdHistorial(idHistorial)
                .orElseThrow(() -> new Exception("Historial no encontrado con id: " + idHistorial));
        
        historialRepository.deleteById(idHistorial);
    }

}

