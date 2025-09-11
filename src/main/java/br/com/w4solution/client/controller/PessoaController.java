package br.com.w4solution.client.controller;


import br.com.w4solution.client.dto.pessoa.CadastroPessoaDto;
import br.com.w4solution.client.dto.pessoa.PessoaDto;
import br.com.w4solution.client.service.pessoa.PessoaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("pessoa")
public class PessoaController {

    @Autowired
    PessoaService service;

    @GetMapping
    public ResponseEntity<List<PessoaDto>> listarPessoas(){
        var pessoas = service.listarPessoas();
        return ResponseEntity.ok().body(pessoas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaDto> buscarPessoa(@PathVariable Long id){
        var pessoa = service.buscarPorId(id);
        return ResponseEntity.ok().body(pessoa);
    }

    @PostMapping
    public ResponseEntity<PessoaDto> cadastrarPessoa(@RequestBody @Valid CadastroPessoaDto dados, UriComponentsBuilder uri){
        var pessoa = service.cadastrarPessoa(dados);
        var path = uri.path("pessoa/{id}").buildAndExpand(pessoa.id()).toUri();
        return ResponseEntity.created(path).body(pessoa);
    }
}
