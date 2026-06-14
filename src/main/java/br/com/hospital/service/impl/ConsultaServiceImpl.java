package br.com.hospital.service.impl;

import br.com.hospital.dto.ConsultaRequest;
import br.com.hospital.dto.ConsultaResponse;
import br.com.hospital.exception.EntidadeNaoEncontradaException;
import br.com.hospital.model.Consulta;
import br.com.hospital.model.Medico;
import br.com.hospital.model.Paciente;
import br.com.hospital.repository.ConsultaRepository;
import br.com.hospital.repository.MedicoRepository;
import br.com.hospital.repository.PacienteRepository;
import br.com.hospital.service.ConsultaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsultaServiceImpl implements ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    @Override
    public ConsultaResponse cadastrar(ConsultaRequest request) {
        Paciente paciente = pacienteRepository.findById(request.pacienteId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Paciente não encontrado com id: " + request.pacienteId()));

        Medico medico = medicoRepository.findById(request.medicoId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Médico não encontrado com id: " + request.medicoId()));

        Consulta consulta = Consulta.builder()
                .paciente(paciente)
                .medico(medico)
                .dataConsulta(request.dataConsulta())
                .observacoes(request.observacoes())
                .build();

        return ConsultaResponse.from(consultaRepository.save(consulta));
    }
}