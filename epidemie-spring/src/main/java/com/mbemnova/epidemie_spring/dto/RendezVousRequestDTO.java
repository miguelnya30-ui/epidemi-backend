package com.mbemnova.epidemie_spring.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class RendezVousRequestDTO {

    @NotNull(message = "L'ID du patient est obligatoire")
    private Long patientId;

    @NotNull(message = "L'ID de l'hôpital est obligatoire")
    private Long hopitalId;

    @NotNull(message = "La date est obligatoire")
    @Future(message = "La date doit être dans le futur")
    private LocalDate date;

    @NotNull(message = "L'heure est obligatoire")
    private LocalTime heure;
}
