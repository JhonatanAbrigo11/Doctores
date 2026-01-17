package com.krakedev.doctores.service;

import java.util.List;
import java.util.Optional;

import com.krakedev.doctores.entity.Historial;

public interface HistorialService {
    Historial crearHistorial(Historial historial);
    List<Historial> listarHistoriales();
    Optional<Historial> buscarPorId(Long idHistorial);
    Historial actualizarHistorial(Long idHistorial, Historial historial);
    void eliminarHistorial(Long idHistorial);
}

