package br.com.w4solution.client.dto.pessoa;

import br.com.w4solution.client.domain.pessoa.Pessoa;
import br.com.w4solution.client.domain.pessoa.endereco.Endereco;

import java.time.LocalDate;

public record PessoaDto(
        Long id,
        String nome,
        String cpf,
        String rg,
        String email,
        String telefone1,
        String telefone2,
        LocalDate dataNascimento,
        Endereco endereco
) {
    public PessoaDto(Pessoa dados){
        this(
                dados.getId(), dados.getNome(), dados.getCpf(), dados.getRg(), dados.getEmail(), dados.getTelefone1(),
                dados.getTelefone2(), dados.getDataNascimento(), dados.getEndereco()
        );
    }
}
