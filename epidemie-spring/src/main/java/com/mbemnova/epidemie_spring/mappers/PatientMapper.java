package com.mbemnova.epidemie_spring.mappers;

import com.mbemnova.epidemie_spring.dto.PatientRequestDTO;
import com.mbemnova.epidemie_spring.dto.PatientResponseDTO;
import com.mbemnova.epidemie_spring.entities.Patient;

public class PatientMapper {

    public static Patient toEntity(PatientRequestDTO dto) {
        Patient patient = new Patient();
        patient.setNom(dto.getNom());
        patient.setPrenom(dto.getPrenom());
        patient.setLocalisation(dto.getLocalisation());
        return patient;
    }

    public static PatientResponseDTO toResponseDTO(Patient patient) {
        PatientResponseDTO dto = new PatientResponseDTO();
        dto.setId(patient.getId());
        dto.setNom(patient.getNom());
        dto.setPrenom(patient.getPrenom());
        dto.setLocalisation(patient.getLocalisation());
        dto.setDateCreation(patient.getDateCreation());
        dto.setDateDerniereModification(patient.getDateDerniereModification());
        return dto;
    }
}
