package com.krakedev.doctores.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.krakedev.doctores.entity.Doctor;
import com.krakedev.doctores.repository.DoctorRepository;
import com.krakedev.doctores.service.DoctorService;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    @Override
    public Doctor crearDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @Override
    public List<Doctor> listarDoctores() {
        return doctorRepository.findAll();
    }

    @Override
    public Optional<Doctor> buscarPorId(Long idDoctor) {
        return doctorRepository.findByIdDoctor(idDoctor);
    }

    @Override
    public Optional<Doctor> buscarPorNombre(String nombreDoctor) {
        return doctorRepository.findByNombreDoctor(nombreDoctor);
    }

    @Override
    @SneakyThrows
    public Doctor actualizarDoctor(Long idDoctor, Doctor doctor) {
        Doctor doctorExistente = doctorRepository.findByIdDoctor(idDoctor)
                .orElseThrow(() -> new Exception("Doctor no encontrado con id: " + idDoctor));

        doctorExistente.setNombreDoctor(doctor.getNombreDoctor());
        doctorExistente.setTelefono(doctor.getTelefono());
        doctorExistente.setEspecialidad(doctor.getEspecialidad());

        return doctorRepository.save(doctorExistente);
    }

    @Override
    @SneakyThrows
    public void eliminarDoctor(Long idDoctor) {
        doctorRepository.findByIdDoctor(idDoctor)
                .orElseThrow(() -> new Exception("Doctor no encontrado con id: " + idDoctor));
        
        doctorRepository.deleteById(idDoctor);
    }

}

