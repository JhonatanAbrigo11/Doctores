package com.krakedev.doctores.service;

import java.util.List;
import java.util.Optional;

import com.krakedev.doctores.entity.Doctor;

public interface DoctorService {
    Doctor crearDoctor(Doctor doctor);
    List<Doctor> listarDoctores();
    Optional<Doctor> buscarPorId(Long idDoctor);
    Optional<Doctor> buscarPorNombre(String nombreDoctor);
    Doctor actualizarDoctor(Long idDoctor, Doctor doctor);
    void eliminarDoctor(Long idDoctor);
}

