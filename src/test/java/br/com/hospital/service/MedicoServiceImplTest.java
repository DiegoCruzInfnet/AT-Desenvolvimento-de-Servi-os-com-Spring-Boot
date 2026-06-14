package br.com.hospital.service;

import br.com.hospital.dto.MedicoRequest;
import br.com.hospital.dto.MedicoResponse;
import br.com.hospital.model.Medico;
import br.com.hospital.model.vo.Crm;
import br.com.hospital.model.vo.Especialidade;
import br.com.hospital.model.vo.Nome;
import br.com.hospital.repository.MedicoRepository;
import br.com.hospital.service.impl.MedicoServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedicoServiceImplTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoServiceImpl medicoService;

    private Medico medico;
    private MedicoRequest request;

    @BeforeEach
    void setUp() {
        medico = Medico.builder()
                .nome(new Nome("Carlos Andrade"))
                .crm(new Crm("123456/SP"))
                .especialidade(Especialidade.CARDIOLOGIA)
                .build();

        request = new MedicoRequest(
                "Carlos Andrade",
                "123456/SP",
                Especialidade.CARDIOLOGIA
        );
    }

    @Test
    @DisplayName("Deve cadastrar médico com sucesso")
    void deveCadastrarMedicoComSucesso() {
        when(medicoRepository.save(any(Medico.class))).thenReturn(medico);

        MedicoResponse response = medicoService.cadastrar(request);

        assertThat(response).isNotNull();
        assertThat(response.nome()).isEqualTo("Carlos Andrade");
        assertThat(response.especialidade()).isEqualTo(Especialidade.CARDIOLOGIA);
        verify(medicoRepository, times(1)).save(any(Medico.class));
    }

    @Test
    @DisplayName("Deve listar todos os médicos")
    void deveListarTodosOsMedicos() {
        when(medicoRepository.findAll()).thenReturn(List.of(medico));

        List<MedicoResponse> responses = medicoService.listar();

        assertThat(responses).hasSize(1);
        assertThat(responses.get(0).crm()).isEqualTo("123456/SP");
        verify(medicoRepository, times(1)).findAll();
    }
}