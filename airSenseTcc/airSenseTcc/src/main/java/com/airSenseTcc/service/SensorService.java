package com.airSenseTcc.service;

import com.airSenseTcc.model.*;
import com.airSenseTcc.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SensorService {

    @Autowired
    private SensorRepository sensorRepo;

    @Autowired
    private AlertaRepository alertaRepo;

    public Sensor salvar(Sensor sensor) {

        // REGRA: solo seco
        if (sensor.getUmidadeSolo() < 30) {
            Alerta alerta = new Alerta();
            alerta.setTipo("Solo seco");
            alerta.setMensagem("A planta precisa ser regada");
            alerta.setData(LocalDateTime.now());
            alerta.setPlanta(sensor.getPlanta());

            alertaRepo.save(alerta);
        }

        return sensorRepo.save(sensor);
    }
}