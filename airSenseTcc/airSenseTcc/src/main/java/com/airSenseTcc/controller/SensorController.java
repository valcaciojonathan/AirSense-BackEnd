package com.airSenseTcc.controller;

import com.airSenseTcc.model.Sensor;
import com.airSenseTcc.service.SensorService;
import com.airSenseTcc.repository.SensorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sensores")
public class SensorController {

    @Autowired
    private SensorService service;

    @Autowired
    private SensorRepository repo;

    // SALVAR
    @PostMapping
    public Sensor salvar(@RequestBody Sensor sensor) {
        return service.salvar(sensor);
    }

    // LISTAR
    @GetMapping
    public List<Sensor> listar() {
        return repo.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Sensor buscar(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Sensor não encontrado"));
    }

    // ATUALIZAR
    @PutMapping("/{id}")
    public Sensor atualizar(@PathVariable Long id, @RequestBody Sensor sensor) {

        Sensor existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Sensor não encontrado"));

        existente.setTemperatura(sensor.getTemperatura());
        existente.setUmidadeAr(sensor.getUmidadeAr());
        existente.setUmidadeSolo(sensor.getUmidadeSolo());

        return repo.save(existente);
    }

    // EXCLUIR
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repo.deleteById(id);
    }
}