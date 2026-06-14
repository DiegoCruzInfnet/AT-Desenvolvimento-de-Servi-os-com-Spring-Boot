package br.com.hospital.service;

import br.com.hospital.dto.PacienteRequest;
import br.com.hospital.dto.PacienteResponse;

import java.util.List;

public interface PacienteService {
    PacienteResponse cadastrar(PacienteRequest request);
    PacienteResponse buscarPorId(Long id);
    List<PacienteResponse> listar();
    void remover(Long id);
}