package br.com.hospital.service.impl;

import br.com.hospital.dto.PacienteRequest;
import br.com.hospital.dto.PacienteResponse;
import br.com.hospital.exception.EntidadeNaoEncontradaException;
import br.com.hospital.model.Paciente;
import br.com.hospital.model.vo.Cpf;
import br.com.hospital.model.vo.Nome;
import br.com.hospital.model.vo.Telefone;
import br.com.hospital.repository.PacienteRepository;
import br.com.hospital.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;

    @Override
    public PacienteResponse cadastrar(PacienteRequest request) {
        Paciente paciente = Paciente.builder()
                .nome(new Nome(request.nome()))
                .cpf(new Cpf(request.cpf()))
                .dataNascimento(request.dataNascimento())
                .telefone(new Telefone(request.telefone()))
                .build();

        return PacienteResponse.from(pacienteRepository.save(paciente));
    }

    @Override
    public PacienteResponse buscarPorId(Long id) {
        return pacienteRepository.findById(id)
                .map(PacienteResponse::from)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Paciente não encontrado com id: " + id));
    }

    @Override
    public List<PacienteResponse> listar() {
        return pacienteRepository.findAll()
                .stream()
                .map(PacienteResponse::from)
                .toList();
    }

    @Override
    public void remover(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new EntidadeNaoEncontradaException("Paciente não encontrado com id: " + id);
        }
        pacienteRepository.deleteById(id);
    }
}