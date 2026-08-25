package com.airSenseTcc.controller;

import com.airSenseTcc.model.Planta;
import com.airSenseTcc.repository.PlantaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plantas")
public class PlantaController {

    @Autowired
    private PlantaRepository repo;

    // ✅ SALVAR
    @PostMapping
    public Planta salvar(@RequestBody Planta planta) {
        return repo.save(planta);
    }

    // ✅ LISTAR
    @GetMapping
    public List<Planta> listar() {
        return repo.findAll();
    }

    // ✅ BUSCAR
    @GetMapping("/{id}")
    public Planta buscar(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Planta não encontrada"));
    }

    // ✅ ATUALIZAR
    @PutMapping("/{id}")
    public Planta atualizar(@PathVariable Long id, @RequestBody Planta planta) {

        Planta existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Planta não encontrada"));

        existente.setNome(planta.getNome());
        existente.setTipo(planta.getTipo());

        return repo.save(existente);
    }

    // ✅ EXCLUIR
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repo.deleteById(id);
    }
}