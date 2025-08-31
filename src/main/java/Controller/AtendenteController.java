package com.atendeteapi.AtendeAPI.controller;

import com.atendeteapi.AtendeAPI.entity.AtendenteEntity;
import com.atendeteapi.AtendeAPI.repository.AtendenteRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/atendente")
public class AtendenteController {

    private final AtendenteRepository repository;

    public AtendenteController(AtendenteRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Iterable<AtendenteEntity> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public AtendenteEntity findById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public AtendenteEntity criar(@RequestBody AtendenteEntity atendente) {
        return repository.save(atendente);
    }

    @PutMapping("/{id}")
    public AtendenteEntity atualizar(@PathVariable Long id, @RequestBody AtendenteEntity dados) {
        AtendenteEntity atendente = repository.findById(id).orElseThrow();
        atendente.setNome(dados.getNome());
        atendente.setCpf(dados.getCpf());
        atendente.setEmail(dados.getEmail());
        atendente.setSenha(dados.getSenha());
        return repository.save(atendente);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
