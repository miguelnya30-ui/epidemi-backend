package com.mbemnova.epidemie_spring.mappers;

import com.mbemnova.epidemie_spring.dto.HopitalRequestDTO;
import com.mbemnova.epidemie_spring.dto.HopitalResponseDTO;
import com.mbemnova.epidemie_spring.entities.Hopital;

public class HopitalMapper {

    public static Hopital toEntity(HopitalRequestDTO dto) {
        Hopital hopital = new Hopital();
        hopital.setNom(dto.getNom());
        hopital.setLocalisation(dto.getLocalisation());
        hopital.setCapacite(dto.getCapacite());
        return hopital;
    }

    public static HopitalResponseDTO toResponseDTO(Hopital hopital) {
        HopitalResponseDTO dto = new HopitalResponseDTO();
        dto.setId(hopital.getId());
        dto.setNom(hopital.getNom());
        dto.setLocalisation(hopital.getLocalisation());
        dto.setCapacite(hopital.getCapacite());
        dto.setDateCreation(hopital.getDateCreation());
        dto.setDateDerniereModification(hopital.getDateDerniereModification());
        return dto;
    }
}
