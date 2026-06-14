package br.com.hospital.service;

import br.com.hospital.dto.ConsultaRequest;
import br.com.hospital.dto.ConsultaResponse;

public interface ConsultaService {
    ConsultaResponse cadastrar(ConsultaRequest request);
}