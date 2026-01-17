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

import com.krakedev.doctores.entity.Doctor;
import com.krakedev.doctores.service.DoctorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/doctores")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping("/registrar")
    public ResponseEntity<?> registrarDoctor(@RequestBody Doctor doctor) {
        Doctor nuevoDoctor = doctorService.crearDoctor(doctor);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoDoctor);
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> listarDoctores() {
        List<Doctor> doctores = doctorService.listarDoctores();
        return ResponseEntity.ok(doctores);
    }

    @GetMapping("/buscar/nombre/{nombre}")
    public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre) {
        Optional<Doctor> doctor = doctorService.buscarPorNombre(nombre);
        return doctor.isPresent() ? ResponseEntity.ok(doctor.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor no encontrado");
    }

    @GetMapping("/buscar/id/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Optional<Doctor> doctor = doctorService.buscarPorId(id);
        return doctor.isPresent() ? ResponseEntity.ok(doctor.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor no encontrado");
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        try {
            Doctor doctorActualizado = new Doctor();
            doctorActualizado.setNombreDoctor(doctor.getNombreDoctor());
            doctorActualizado.setTelefono(doctor.getTelefono());
            doctorActualizado.setEspecialidad(doctor.getEspecialidad());

            Doctor doctorBDD = doctorService.actualizarDoctor(id, doctorActualizado);
            return ResponseEntity.ok(doctorBDD);
        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor no encontrado con id: " + id);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminarDoctor(@PathVariable Long id) {
        try {
            doctorService.eliminarDoctor(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor no encontrado con id: " + id);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

}

