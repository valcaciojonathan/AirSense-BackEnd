package com.airSenseTcc.controller;

import com.airSenseTcc.model.Historico;
import com.airSenseTcc.repository.HistoricoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historico")
public class HistoricoController {

    @Autowired
    private HistoricoRepository repo;

    @GetMapping
    public List<Historico> listar() {
        return repo.findAll();
    }
}