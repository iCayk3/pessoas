package br.com.w4solution.client.dto.pessoa;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CadastroPessoaDto(
    @NotBlank String nome,
    @NotBlank String cpf,
    @NotBlank String rg,
    @NotBlank String email,
    @NotBlank String telefone1,
    String telefone2,
    @NotNull LocalDate dataNascimento,
    @NotBlank String logradouro,
    @NotBlank String numero,
    @NotBlank String complemento,
    @NotBlank String bairro,
    @NotBlank String cidade,
    @NotBlank String estado,
    @NotBlank String cep
) {
}
