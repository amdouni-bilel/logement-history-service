package com.example.logement_history_service.events;

import lombok.*;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LogementEvent {

    private String type;
    private String reference;
    private String adresse;
    private String delegation;
    private String gouvernorat;
    private String typeLogement;
    private String description;
    private float prix;
    private Instant dateEvent;
}
