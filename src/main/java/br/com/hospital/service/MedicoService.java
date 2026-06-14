package br.com.hospital.service;

import br.com.hospital.dto.MedicoRequest;
import br.com.hospital.dto.MedicoResponse;

import java.util.List;

public interface MedicoService {
    MedicoResponse cadastrar(MedicoRequest request);
    List<MedicoResponse> listar();
    List<MedicoResponse> listarPorQuantidadeDeConsultas();
}