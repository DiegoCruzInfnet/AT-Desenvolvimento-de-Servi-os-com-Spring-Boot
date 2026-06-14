package br.com.hospital.service;

import br.com.hospital.dto.PacienteRequest;
import br.com.hospital.dto.PacienteResponse;
import br.com.hospital.exception.EntidadeNaoEncontradaException;
import br.com.hospital.model.Paciente;
import br.com.hospital.model.vo.Cpf;
import br.com.hospital.model.vo.Nome;
import br.com.hospital.model.vo.Telefone;
import br.com.hospital.repository.PacienteRepository;
import br.com.hospital.service.impl.PacienteServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PacienteServiceImplTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteServiceImpl pacienteService;

    private Paciente paciente;
    private PacienteRequest request;

    @BeforeEach
    void setUp() {
        paciente = Paciente.builder()
                .nome(new Nome("João Silva"))
                .cpf(new Cpf("11122233344"))
                .dataNascimento(LocalDate.of(1990, 5, 20))
                .telefone(new Telefone("11999990001"))
                .build();

        request = new PacienteRequest(
                "João Silva",
                "11122233344",
                LocalDate.of(1990, 5, 20),
                "11999990001"
        );
    }

    @Test
    @DisplayName("Deve cadastrar paciente com sucesso")
    void deveCadastrarPacienteComSucesso() {
        when(pacienteRepository.save(any(Paciente.class))).thenReturn(paciente);

        PacienteResponse response = pacienteService.cadastrar(request);

        assertThat(response).isNotNull();
        assertThat(response.nome()).isEqualTo("João Silva");
        assertThat(response.cpf()).isEqualTo("11122233344");
        verify(pacienteRepository, times(1)).save(any(Paciente.class));
    }

    @Test
    @DisplayName("Deve buscar paciente por ID com sucesso")
    void deveBuscarPacientePorIdComSucesso() {
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        PacienteResponse response = pacienteService.buscarPorId(1L);

        assertThat(response).isNotNull();
        assertThat(response.nome()).isEqualTo("João Silva");
        verify(pacienteRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção quando paciente não encontrado por ID")
    void deveLancarExcecaoQuandoPacienteNaoEncontrado() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> pacienteService.buscarPorId(99L))
                .isInstanceOf(EntidadeNaoEncontradaException.class)
                .hasMessageContaining("99");

        verify(pacienteRepository, times(1)).findById(99L);
    }

    @Test
    @DisplayName("Deve listar todos os pacientes")
    void deveListarTodosOsPacientes() {
        when(pacienteRepository.findAll()).thenReturn(List.of(paciente));

        List<PacienteResponse> responses = pacienteService.listar();

        assertThat(responses).hasSize(1);
        assertThat(responses.get(0).nome()).isEqualTo("João Silva");
        verify(pacienteRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve remover paciente com sucesso")
    void deveRemoverPacienteComSucesso() {
        when(pacienteRepository.existsById(1L)).thenReturn(true);
        doNothing().when(pacienteRepository).deleteById(1L);

        pacienteService.remover(1L);

        verify(pacienteRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção ao remover paciente inexistente")
    void deveLancarExcecaoAoRemoverPacienteInexistente() {
        when(pacienteRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> pacienteService.remover(99L))
                .isInstanceOf(EntidadeNaoEncontradaException.class)
                .hasMessageContaining("99");

        verify(pacienteRepository, never()).deleteById(any());
    }
}