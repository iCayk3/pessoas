package br.com.w4solution.client.domain.pessoa;

import br.com.w4solution.client.domain.pessoa.endereco.Endereco;
import br.com.w4solution.client.dto.pessoa.CadastroPessoaDto;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "pessoas")
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@AllArgsConstructor
@NoArgsConstructor
public class Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column(unique = true)
    private String cpf;
    private String rg;
    private String email;
    private String telefone1;
    private String telefone2;
    private LocalDate dataNascimento;
    @Embedded
    private Endereco endereco;

    public Pessoa(CadastroPessoaDto dados) {
        this.nome = dados.nome();
        this.cpf = dados.cpf();
        this.rg = dados.rg();
        this.email = dados.email();
        this.telefone1 = dados.telefone1();
        this.telefone2 = dados.telefone2();
        this.dataNascimento = dados.dataNascimento();
        this.endereco = new Endereco(dados);
    }
}
