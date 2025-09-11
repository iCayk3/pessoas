package br.com.w4solution.client.service.pessoa;

import br.com.w4solution.client.domain.pessoa.Pessoa;
import br.com.w4solution.client.dto.pessoa.CadastroPessoaDto;
import br.com.w4solution.client.dto.pessoa.PessoaDto;
import br.com.w4solution.client.repository.pessoa.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    @Autowired
    PessoaRepository repository;

    public List<PessoaDto> listarPessoas() {
        return repository.findAll().stream().map(PessoaDto::new).toList();
    }

    public PessoaDto buscarPorId(Long id) {
        var pessoa = repository.findById(id);
        if(pessoa.isEmpty()){
            throw new RuntimeException("Pessoa não encontrada");
        }
        return new PessoaDto(pessoa.get());
    }

    public PessoaDto cadastrarPessoa(CadastroPessoaDto dados) {
        var pessoa = new Pessoa(dados);
        repository.save(pessoa);
        return new PessoaDto(pessoa);
    }

}
