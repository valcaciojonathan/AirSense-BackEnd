package com.airSenseTcc.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Historico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double temperatura;
    private Double umidadeAr;
    private Double umidadeSolo;
    private LocalDateTime data;

    @ManyToOne
    private Planta planta;

    // getters e setters
}