package br.com.hospital.dto;

import br.com.hospital.model.Paciente;

import java.time.LocalDate;

public record PacienteResponse(
        Long id,
        String nome,
        String cpf,
        LocalDate dataNascimento,
        String telefone
) {
    public static PacienteResponse from(Paciente paciente) {
        return new PacienteResponse(
                paciente.getId(),
                paciente.getNome().valor(),
                paciente.getCpf().valor(),
                paciente.getDataNascimento(),
                paciente.getTelefone().valor()
        );
    }
}