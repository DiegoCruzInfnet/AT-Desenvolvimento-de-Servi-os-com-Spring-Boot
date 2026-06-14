package br.com.hospital.dto;

import br.com.hospital.model.vo.Especialidade;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MedicoRequest(
        @NotBlank String nome,
        @NotBlank String crm,
        @NotNull Especialidade especialidade
) {}