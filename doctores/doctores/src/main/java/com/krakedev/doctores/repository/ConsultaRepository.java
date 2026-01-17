package com.krakedev.doctores.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.krakedev.doctores.entity.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    @Query("SELECT c FROM Consulta c JOIN FETCH c.doctor JOIN FETCH c.paciente")
    List<Consulta> findAllWithDoctorAndPaciente();

}

