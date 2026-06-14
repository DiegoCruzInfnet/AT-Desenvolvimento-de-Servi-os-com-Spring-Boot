package br.com.hospital.model;

import br.com.hospital.model.vo.Crm;
import br.com.hospital.model.vo.Especialidade;
import br.com.hospital.model.vo.Nome;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Collections;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "medicos")
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "nome"))
    private Nome nome;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "crm", unique = true))
    private Crm crm;

    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;

    @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Consulta> consultas;

    public List<Consulta> getConsultas() {
        return Collections.unmodifiableList(consultas);
    }
}