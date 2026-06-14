package br.com.hospital.model;

import br.com.hospital.model.vo.Cpf;
import br.com.hospital.model.vo.Nome;
import br.com.hospital.model.vo.Telefone;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "pacientes")
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "nome"))
    private Nome nome;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "cpf", unique = true, length = 11))
    private Cpf cpf;

    private LocalDate dataNascimento;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "telefone"))
    private Telefone telefone;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Consulta> consultas;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Internacao> internacoes;

    public List<Consulta> getConsultas() {
        return Collections.unmodifiableList(consultas);
    }

    public List<Internacao> getInternacoes() {
        return Collections.unmodifiableList(internacoes);
    }
}