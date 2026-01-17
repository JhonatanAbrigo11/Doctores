package com.krakedev.doctores.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_paciente")
    private Long idPaciente;
    @Column(name = "nombre_paciente")
    private String nombrePaciente;
    @Column(name = "edad")
    private int edad;
    @Column(name = "fecha_nacimiento")
    private LocalDate fecha_nacimiento;

}
