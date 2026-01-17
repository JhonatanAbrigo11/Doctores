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

import com.krakedev.doctores.entity.Receta;
import com.krakedev.doctores.service.RecetaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/recetas")
@RequiredArgsConstructor
public class RecetaController {

    private final RecetaService recetaService;

    @PostMapping("/registrar")
    public ResponseEntity<?> registrarReceta(@RequestBody Receta receta) {
        Receta nuevaReceta = recetaService.crearReceta(receta);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaReceta);
    }

    @GetMapping
    public ResponseEntity<List<Receta>> listarRecetas() {
        List<Receta> recetas = recetaService.listarRecetas();
        return ResponseEntity.ok(recetas);
    }

    @GetMapping("/buscar/id/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Optional<Receta> receta = recetaService.buscarPorId(id);
        return receta.isPresent() ? ResponseEntity.ok(receta.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Receta no encontrada");
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarReceta(@PathVariable Long id, @RequestBody Receta receta) {
        try {
            Receta recetaActualizada = new Receta();
            recetaActualizada.setNombreMedicamento(receta.getNombreMedicamento());
            recetaActualizada.setIndicaciones(receta.getIndicaciones());
            recetaActualizada.setConsulta(receta.getConsulta());

            Receta recetaBDD = recetaService.actualizarReceta(id, recetaActualizada);
            return ResponseEntity.ok(recetaBDD);
        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Receta no encontrada con id: " + id);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminarReceta(@PathVariable Long id) {
        try {
            recetaService.eliminarReceta(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Receta no encontrada con id: " + id);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

}

