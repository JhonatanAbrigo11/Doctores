package com.krakedev.doctores.service;

import java.util.List;

import com.krakedev.doctores.entity.Consulta;

public interface ConsultaService {
    Consulta crearConsulta(Consulta consulta);
    List<Consulta> listarConsultas();
}

