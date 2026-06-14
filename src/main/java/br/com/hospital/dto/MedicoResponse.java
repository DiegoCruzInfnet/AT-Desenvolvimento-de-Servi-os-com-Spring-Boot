package br.com.hospital.dto;

import br.com.hospital.model.Medico;
import br.com.hospital.model.vo.Especialidade;

public record MedicoResponse(
        Long id,
        String nome,
        String crm,
        Especialidade especialidade
) {
    public static MedicoResponse from(Medico medico) {
        return new MedicoResponse(
                medico.getId(),
                medico.getNome().valor(),
                medico.getCrm().valor(),
                medico.getEspecialidade()
        );
    }
}