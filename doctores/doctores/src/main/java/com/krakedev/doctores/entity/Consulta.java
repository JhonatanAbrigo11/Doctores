package com.krakedev.doctores.entity;

import java.time.LocalDate;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Consulta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_consulta")
    private Long idConsulta;

    @Column(name = "fecha")
    private LocalDate fechaConsulta;

    @Column(name = "motivo")
    private String motivo;
    @ManyToOne
    @JoinColumn(name = "paciente", referencedColumnName = "id_paciente")
    private Paciente paciente;
    @ManyToOne
    @JoinColumn(name = "doctor", referencedColumnName = "id_doctor")
    private Doctor doctor;
}
