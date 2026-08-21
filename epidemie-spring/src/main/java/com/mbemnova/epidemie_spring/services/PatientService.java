package com.mbemnova.epidemie_spring.services;

import com.mbemnova.epidemie_spring.dto.PatientRequestDTO;
import com.mbemnova.epidemie_spring.dto.PatientResponseDTO;
import com.mbemnova.epidemie_spring.entities.Patient;
import com.mbemnova.epidemie_spring.mappers.PatientMapper;
import com.mbemnova.epidemie_spring.repositories.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public PatientResponseDTO creerPatient(PatientRequestDTO dto) {
        Patient patient = PatientMapper.toEntity(dto);
        Patient saved = patientRepository.save(patient);
        return PatientMapper.toResponseDTO(saved);
    }

    public List<PatientResponseDTO> getAllPatients() {
        return patientRepository.findAll().stream()
                .map(PatientMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public PatientResponseDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient non trouvé"));
        return PatientMapper.toResponseDTO(patient);
    }

    // Méthode utilitaire pour récupérer l'entité (utilisée par RendezVousService)
    public Patient getPatientEntity(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient non trouvé"));
    }
}