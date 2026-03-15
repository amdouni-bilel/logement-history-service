package com.example.logement_history_service.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Data
public class LogementHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int reference;
    private String eventType;
    private String adresse;
    private String delegation;
    private String gouvernorat;
    private String typeLogement;
    private String description;
    private float prix;
    private Instant dateEvent;
}
