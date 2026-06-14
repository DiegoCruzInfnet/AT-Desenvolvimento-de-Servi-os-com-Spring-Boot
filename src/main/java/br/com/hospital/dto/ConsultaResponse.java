package br.com.hospital.dto;

import br.com.hospital.model.Consulta;

import java.time.LocalDateTime;

public record ConsultaResponse(
        Long id,
        Long pacienteId,
        String nomePaciente,
        Long medicoId,
        String nomeMedico,
        LocalDateTime dataConsulta,
        String observacoes
) {
    public static ConsultaResponse from(Consulta consulta) {
        return new ConsultaResponse(
                consulta.getId(),
                consulta.getPaciente().getId(),
                consulta.getPaciente().getNome().valor(),
                consulta.getMedico().getId(),
                consulta.getMedico().getNome().valor(),
                consulta.getDataConsulta(),
                consulta.getObservacoes()
        );
    }
}