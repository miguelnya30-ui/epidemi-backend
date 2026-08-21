package com.mbemnova.epidemie_spring.dto;

import com.mbemnova.epidemie_spring.enums.StatutRendezVous;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class RendezVousResponseDTO {
    private Long id;
    private PatientResponseDTO patient;   // infos complètes du patient
    private HopitalResponseDTO hopital;   // infos complètes de l'hôpital
    private LocalDate date;
    private LocalTime heure;
    private StatutRendezVous statut;
    private LocalDateTime dateCreation;
    private LocalDateTime dateDerniereModification;
}
