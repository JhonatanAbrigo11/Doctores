package com.krakedev.doctores.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krakedev.doctores.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    Optional<Doctor> findByIdDoctor(Long idDoctor);

    Optional<Doctor> findByNombreDoctor(String nombreDoctor);

    Optional<Doctor> findByTelefono(String telefono);

    List<Doctor> findAll();

}

