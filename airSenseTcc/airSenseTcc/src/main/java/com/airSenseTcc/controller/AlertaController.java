package com.airSenseTcc.controller;

import com.airSenseTcc.model.Alerta;
import com.airSenseTcc.repository.AlertaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alertas")
public class AlertaController {

    @Autowired
    private AlertaRepository repo;

    // ✅ LISTAR
    @GetMapping
    public List<Alerta> listar() {
        return repo.findAll();
    }

    // ✅ BUSCAR
    @GetMapping("/{id}")
    public Alerta buscar(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Alerta não encontrado"));
    }

    // ✅ EXCLUIR
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repo.deleteById(id);
    }
}