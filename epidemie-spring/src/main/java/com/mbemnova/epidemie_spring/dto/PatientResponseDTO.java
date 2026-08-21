package com.mbemnova.epidemie_spring.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PatientResponseDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String localisation;
    private LocalDateTime dateCreation;
    private LocalDateTime dateDerniereModification;
}
