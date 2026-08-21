package com.mbemnova.epidemie_spring.services;

import com.mbemnova.epidemie_spring.dto.HopitalRequestDTO;
import com.mbemnova.epidemie_spring.dto.HopitalResponseDTO;
import com.mbemnova.epidemie_spring.entities.Hopital;
import com.mbemnova.epidemie_spring.entities.Patient;
import com.mbemnova.epidemie_spring.mappers.HopitalMapper;
import com.mbemnova.epidemie_spring.repositories.HopitalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HopitalService {

    private final HopitalRepository hopitalRepository;

    @Transactional
    public HopitalResponseDTO creerHopital(HopitalRequestDTO dto) {
        Hopital hopital = HopitalMapper.toEntity(dto);
        Hopital saved = hopitalRepository.save(hopital);
        return HopitalMapper.toResponseDTO(saved);
    }

    public List<HopitalResponseDTO> getAllHopitaux() {
        return hopitalRepository.findAll().stream()
                .map(HopitalMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public HopitalResponseDTO getHopitalById(Long id) {
        Hopital hopital = hopitalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hôpital non trouvé"));
        return HopitalMapper.toResponseDTO(hopital);
    }

    public List<HopitalResponseDTO> getHopitauxDisponiblesPourPatient(Patient patient) {
        List<Hopital> disponibles = hopitalRepository.findHopitauxDisponibles();
        List<Hopital> memeLocalisation = disponibles.stream()
                .filter(h -> h.getLocalisation().equalsIgnoreCase(patient.getLocalisation()))
                .collect(Collectors.toList());
        List<Hopital> result = memeLocalisation.isEmpty() ? disponibles : memeLocalisation;
        return result.stream()
                .map(HopitalMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
