package com.krakedev.doctores.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.krakedev.doctores.entity.Consulta;
import com.krakedev.doctores.repository.ConsultaRepository;
import com.krakedev.doctores.service.ConsultaService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConsultaServiceImpl implements ConsultaService {

    private final ConsultaRepository consultaRepository;

    @Override
    public Consulta crearConsulta(Consulta consulta) {
        return consultaRepository.save(consulta);
    }

    @Override
    public List<Consulta> listarConsultas() {
        return consultaRepository.findAllWithDoctorAndPaciente();
    }

}

