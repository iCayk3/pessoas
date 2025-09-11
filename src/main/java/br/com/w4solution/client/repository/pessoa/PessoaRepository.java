package br.com.w4solution.client.repository.pessoa;

import br.com.w4solution.client.domain.pessoa.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
