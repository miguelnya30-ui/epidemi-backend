package com.mbemnova.epidemie_spring.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class HopitalRequestDTO {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom doit faire entre 2 et 100 caractères")
    private String nom;

    @NotBlank(message = "La localisation est obligatoire")
    @Size(min = 2, max = 100, message = "La localisation doit faire entre 2 et 100 caractères")
    private String localisation;

    @NotNull(message = "La capacité est obligatoire")
    @Min(value = 1, message = "La capacité minimale est 1")
    @Max(value = 500, message = "La capacité maximale est 500")
    private Integer capacite;
}