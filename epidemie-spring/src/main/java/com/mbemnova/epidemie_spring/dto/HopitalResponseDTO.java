package com.mbemnova.epidemie_spring.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HopitalResponseDTO {
    private Long id;
    private String nom;
    private String localisation;
    private Integer capacite;
    private LocalDateTime dateCreation;
    private LocalDateTime dateDerniereModification;
}
