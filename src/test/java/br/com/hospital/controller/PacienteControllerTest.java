package br.com.hospital.controller;

import br.com.hospital.repository.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PacienteControllerTest {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = org.springframework.test.web.servlet.setup.MockMvcBuilders
                .webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();
        pacienteRepository.deleteAll();
    }

    @Test
    @DisplayName("Deve cadastrar paciente via API")
    @WithMockUser(roles = "ADMIN")
    void deveCadastrarPaciente() throws Exception {
        String json = """
                {
                    "nome": "Ana Paula",
                    "cpf": "99988877766",
                    "dataNascimento": "1995-03-10",
                    "telefone": "11988887777"
                }
                """;

        mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Ana Paula"))
                .andExpect(jsonPath("$.cpf").value("99988877766"));
    }

    @Test
    @DisplayName("Deve buscar paciente cadastrado por ID")
    @WithMockUser(roles = "USER")
    void deveBuscarPacientePorId() throws Exception {
        String json = """
                {
                    "nome": "Ana Paula",
                    "cpf": "99988877766",
                    "dataNascimento": "1995-03-10",
                    "telefone": "11988887777"
                }
                """;

        String response = mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("admin").roles("ADMIN")))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(get("/pacientes/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ana Paula"))
                .andExpect(jsonPath("$.id").value(id));
    }

    @Test
    @DisplayName("Deve listar todos os pacientes")
    @WithMockUser(roles = "USER")
    void deveListarPacientes() throws Exception {
        String json = """
                {
                    "nome": "Ana Paula",
                    "cpf": "99988877766",
                    "dataNascimento": "1995-03-10",
                    "telefone": "11988887777"
                }
                """;

        mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("admin").roles("ADMIN")))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/pacientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].nome").value("Ana Paula"));
    }

    @Test
    @DisplayName("Deve excluir paciente")
    @WithMockUser(roles = "ADMIN")
    void deveExcluirPaciente() throws Exception {
        String json = """
                {
                    "nome": "Ana Paula",
                    "cpf": "99988877766",
                    "dataNascimento": "1995-03-10",
                    "telefone": "11988887777"
                }
                """;

        String response = mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(delete("/pacientes/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/pacientes/{id}", id))
                .andExpect(status().isNotFound());
    }
}