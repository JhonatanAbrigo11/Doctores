package com.krakedev.doctores.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krakedev.doctores.entity.Historial;
import com.krakedev.doctores.service.HistorialService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/historiales")
@RequiredArgsConstructor
public class HistorialController {

    private final HistorialService historialService;

    @PostMapping("/registrar")
    public ResponseEntity<?> registrarHistorial(@RequestBody Historial historial) {
        Historial nuevoHistorial = historialService.crearHistorial(historial);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoHistorial);
    }

    @GetMapping
    public ResponseEntity<List<Historial>> listarHistoriales() {
        List<Historial> historiales = historialService.listarHistoriales();
        return ResponseEntity.ok(historiales);
    }

    @GetMapping("/buscar/id/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Optional<Historial> historial = historialService.buscarPorId(id);
        return historial.isPresent() ? ResponseEntity.ok(historial.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Historial no encontrado");
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarHistorial(@PathVariable Long id, @RequestBody Historial historial) {
        try {
            Historial historialActualizado = new Historial();
            historialActualizado.setPaciente(historial.getPaciente());
            historialActualizado.setAntecedentes(historial.getAntecedentes());
            historialActualizado.setAlergias(historial.getAlergias());

            Historial historialBDD = historialService.actualizarHistorial(id, historialActualizado);
            return ResponseEntity.ok(historialBDD);
        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Historial no encontrado con id: " + id);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminarHistorial(@PathVariable Long id) {
        try {
            historialService.eliminarHistorial(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Historial no encontrado con id: " + id);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

}

