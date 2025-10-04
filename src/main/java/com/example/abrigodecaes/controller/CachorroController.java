package com.example.abrigodecaes.controller;

import com.example.abrigodecaes.model.Cachorro;
import com.example.abrigodecaes.repository.CachorroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/cachorros")
public class CachorroController {

    @Autowired
    private CachorroRepository cachorroRepository;

    @GetMapping("/nao-adotados")
    public List<Cachorro> listarNaoAdotados() {
        return cachorroRepository.findByDataAdocaoIsNullOrderByDataEntradaAsc();
    }

    @GetMapping("/adotados")
    public List<Cachorro> listarAdotados() {
        return cachorroRepository.findByDataAdocaoIsNotNullOrderByDataEntradaAsc();
    }

    @PostMapping
    public Cachorro cadastrar(@RequestBody Cachorro cachorro) {
        return cachorroRepository.save(cachorro);
    }

    @PutMapping("/{id}/adotar")
    public ResponseEntity<Cachorro> adotar(@PathVariable Long id) {
        return cachorroRepository.findById(id)
                .map(cachorro -> {
                    cachorro.setDataAdocao(new Date());
                    Cachorro cachorroAtualizado = cachorroRepository.save(cachorro);
                    return ResponseEntity.ok(cachorroAtualizado);
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(@PathVariable Long id) {
        return cachorroRepository.findById(id)
                .map(cachorro -> {
                    cachorroRepository.delete(cachorro);
                    return ResponseEntity.ok().build();
                }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cachorro> getCachorroById(@PathVariable Long id) {
        return cachorroRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cachorro> atualizarCachorro(@PathVariable Long id, @RequestBody Cachorro cachorroDetails) {
        return cachorroRepository.findById(id)
                .map(cachorro -> {
                    cachorro.setNomeProvisorio(cachorroDetails.getNomeProvisorio());
                    cachorro.setIdadeEstimada(cachorroDetails.getIdadeEstimada());
                    cachorro.setRaca(cachorroDetails.getRaca());
                    cachorro.setDataEntrada(cachorroDetails.getDataEntrada());
                    cachorro.setPorte(cachorroDetails.getPorte());
                    cachorro.setCondicoesChegada(cachorroDetails.getCondicoesChegada());
                    cachorro.setNomeRecebedor(cachorroDetails.getNomeRecebedor());
                    Cachorro updatedCachorro = cachorroRepository.save(cachorro);
                    return ResponseEntity.ok(updatedCachorro);
                }).orElse(ResponseEntity.notFound().build());
    }
}