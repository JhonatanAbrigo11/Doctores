package com.krakedev.doctores.entity;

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
public class Receta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReceta;

    @Column(name = "nombre_medicamento")
    private String nombreMedicamento;
    @Column(name = "indicaciones")
    private String indicaciones;
    @ManyToOne
    @JoinColumn(name = "consulta", referencedColumnName = "id_consulta")
    private Consulta consulta;
}
