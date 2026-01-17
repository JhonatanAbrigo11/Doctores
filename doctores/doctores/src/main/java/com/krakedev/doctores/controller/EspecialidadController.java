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

import com.krakedev.doctores.entity.Especialidad;
import com.krakedev.doctores.service.EspecialidadService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/especialidades")
@RequiredArgsConstructor
public class EspecialidadController {

    private final EspecialidadService especialidadService;

    @PostMapping("/registrar")
    public ResponseEntity<?> registrarEspecialidad(@RequestBody Especialidad especialidad) {
        Especialidad nuevaEspecialidad = especialidadService.crearEspecialidad(especialidad);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaEspecialidad);
    }

    @GetMapping
    public ResponseEntity<List<Especialidad>> listarEspecialidades() {
        List<Especialidad> especialidades = especialidadService.listarEspecialidades();
        return ResponseEntity.ok(especialidades);
    }

    @GetMapping("/buscar/nombre/{nombre}")
    public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre) {
        Optional<Especialidad> especialidad = especialidadService.buscarPorNombre(nombre);
        return especialidad.isPresent() ? ResponseEntity.ok(especialidad.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Especialidad no encontrada");
    }

    @GetMapping("/buscar/id/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Optional<Especialidad> especialidad = especialidadService.buscarPorId(id);
        return especialidad.isPresent() ? ResponseEntity.ok(especialidad.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Especialidad no encontrada");
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarEspecialidad(@PathVariable Long id, @RequestBody Especialidad especialidad) {
        try {
            Especialidad especialidadActualizada = new Especialidad();
            especialidadActualizada.setNombreEspecialidad(especialidad.getNombreEspecialidad());

            Especialidad especialidadBDD = especialidadService.actualizarEspecialidad(id, especialidadActualizada);
            return ResponseEntity.ok(especialidadBDD);
        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Especialidad no encontrada con id: " + id);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminarEspecialidad(@PathVariable Long id) {
        try {
            especialidadService.eliminarEspecialidad(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Especialidad no encontrada con id: " + id);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

}

