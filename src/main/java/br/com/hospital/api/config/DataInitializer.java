package br.com.hospital.api.config;

import br.com.hospital.model.Medico;
import br.com.hospital.model.Paciente;
import br.com.hospital.model.vo.*;
import br.com.hospital.repository.MedicoRepository;
import br.com.hospital.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    @Override
    public void run(String... args) {
        inserirMedicos();
        inserirPacientes();
    }

    private void inserirMedicos() {
        if (medicoRepository.count() > 0) {
            log.info("Médicos já cadastrados, pulando inicialização.");
            return;
        }

        medicoRepository.save(Medico.builder()
                .nome(new Nome("Carlos Andrade"))
                .crm(new Crm("123456/SP"))
                .especialidade(Especialidade.CARDIOLOGIA)
                .build());

        medicoRepository.save(Medico.builder()
                .nome(new Nome("Fernanda Lima"))
                .crm(new Crm("654321/SP"))
                .especialidade(Especialidade.ORTOPEDIA)
                .build());

        log.info("Médicos iniciais cadastrados.");
    }

    private void inserirPacientes() {
        if (pacienteRepository.count() > 0) {
            log.info("Pacientes já cadastrados, pulando inicialização.");
            return;
        }

        pacienteRepository.save(Paciente.builder()
                .nome(new Nome("João Silva"))
                .cpf(new Cpf("11122233344"))
                .telefone(new Telefone("11999990001"))
                .dataNascimento(LocalDate.of(1990, 5, 20))
                .build());

        pacienteRepository.save(Paciente.builder()
                .nome(new Nome("Maria Oliveira"))
                .cpf(new Cpf("55566677788"))
                .telefone(new Telefone("11999990002"))
                .dataNascimento(LocalDate.of(1985, 8, 15))
                .build());

        log.info("Pacientes iniciais cadastrados.");
    }
}