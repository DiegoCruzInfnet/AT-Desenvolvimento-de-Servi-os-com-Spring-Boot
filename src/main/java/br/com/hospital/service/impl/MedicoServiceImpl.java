package br.com.hospital.service.impl;

import br.com.hospital.dto.MedicoRequest;
import br.com.hospital.dto.MedicoResponse;
import br.com.hospital.model.Medico;
import br.com.hospital.model.vo.Crm;
import br.com.hospital.model.vo.Nome;
import br.com.hospital.repository.MedicoRepository;
import br.com.hospital.service.MedicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository medicoRepository;

    @Override
    public MedicoResponse cadastrar(MedicoRequest request) {
        Medico medico = Medico.builder()
                .nome(new Nome(request.nome()))
                .crm(new Crm(request.crm()))
                .especialidade(request.especialidade())
                .build();

        return MedicoResponse.from(medicoRepository.save(medico));
    }

    @Override
    public List<MedicoResponse> listar() {
        return medicoRepository.findAll()
                .stream()
                .map(MedicoResponse::from)
                .toList();
    }

    @Override
    public List<MedicoResponse> listarPorQuantidadeDeConsultas() {
        return medicoRepository.findAllOrderByQuantidadeDeConsultas()
                .stream()
                .map(MedicoResponse::from)
                .toList();
    }
}