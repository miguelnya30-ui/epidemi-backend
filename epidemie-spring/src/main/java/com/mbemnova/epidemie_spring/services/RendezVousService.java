package com.mbemnova.epidemie_spring.services;

import com.mbemnova.epidemie_spring.dto.HopitalResponseDTO;
import com.mbemnova.epidemie_spring.dto.PatientResponseDTO;
import com.mbemnova.epidemie_spring.dto.RendezVousRequestDTO;
import com.mbemnova.epidemie_spring.dto.RendezVousResponseDTO;
import com.mbemnova.epidemie_spring.entities.Hopital;
import com.mbemnova.epidemie_spring.entities.Patient;
import com.mbemnova.epidemie_spring.entities.RendezVous;
import com.mbemnova.epidemie_spring.enums.StatutRendezVous;
import com.mbemnova.epidemie_spring.mappers.HopitalMapper;
import com.mbemnova.epidemie_spring.mappers.PatientMapper;
import com.mbemnova.epidemie_spring.repositories.HopitalRepository;
import com.mbemnova.epidemie_spring.repositories.PatientRepository;
import com.mbemnova.epidemie_spring.repositories.RendezVousRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RendezVousService {

    private final RendezVousRepository rendezVousRepository;
    private final HopitalRepository hopitalRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public RendezVousResponseDTO creerRendezVous(RendezVousRequestDTO dto) {
        // 1. Récupérer les entités
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient non trouvé"));
        Hopital hopital = hopitalRepository.findById(dto.getHopitalId())
                .orElseThrow(() -> new RuntimeException("Hôpital non trouvé"));

        // 2. Vérifier la capacité
        long nbRdvActifs = rendezVousRepository.countByHopitalAndStatut(hopital, StatutRendezVous.CONFIRME);
        if (nbRdvActifs >= hopital.getCapacite()) {
            throw new RuntimeException("L'hôpital a atteint sa capacité maximale.");
        }

        // 3. Vérifier le conflit d'horaire
        boolean existe = rendezVousRepository.existsByHopitalAndDateAndHeureAndStatut(
                hopital, dto.getDate(), dto.getHeure(), StatutRendezVous.CONFIRME);
        if (existe) {
            throw new RuntimeException("Un rendez-vous existe déjà à cette date et heure dans cet hôpital.");
        }

        // 4. Créer et sauvegarder le rendez-vous
        RendezVous rendezVous = new RendezVous();
        rendezVous.setPatient(patient);
        rendezVous.setHopital(hopital);
        rendezVous.setDate(dto.getDate());
        rendezVous.setHeure(dto.getHeure());
        rendezVous.setStatut(StatutRendezVous.CONFIRME);

        RendezVous saved = rendezVousRepository.save(rendezVous);

        // 5. Construire la réponse avec les DTO
        return buildResponseDTO(saved);
    }

    @Transactional
    public RendezVousResponseDTO annulerRendezVous(Long id) {
        RendezVous rendezVous = rendezVousRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rendez-vous non trouvé"));

        if (rendezVous.getStatut() == StatutRendezVous.ANNULE) {
            throw new RuntimeException("Ce rendez-vous est déjà annulé.");
        }

        rendezVous.setStatut(StatutRendezVous.ANNULE);
        RendezVous saved = rendezVousRepository.save(rendezVous);
        return buildResponseDTO(saved);
    }

    public List<RendezVousResponseDTO> getAllRendezVous() {
        return rendezVousRepository.findAll().stream()
                .map(this::buildResponseDTO)
                .collect(Collectors.toList());
    }

    // Statistiques (inchangé)
    public Map<String, Long> getStatistiques() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("nombrePatients", patientRepository.count());
        stats.put("nombreHopitaux", hopitalRepository.count());
        stats.put("nombreRendezVous", rendezVousRepository.count());
        return stats;
    }

    // Méthode utilitaire pour construire la réponse DTO à partir d'une entité
    private RendezVousResponseDTO buildResponseDTO(RendezVous rendezVous) {
        RendezVousResponseDTO response = new RendezVousResponseDTO();
        response.setId(rendezVous.getId());
        response.setDate(rendezVous.getDate());
        response.setHeure(rendezVous.getHeure());
        response.setStatut(rendezVous.getStatut());
        response.setDateCreation(rendezVous.getDateCreation());
        response.setDateDerniereModification(rendezVous.getDateDerniereModification());

        // Mapper le patient et l'hôpital en DTO
        PatientResponseDTO patientDTO = PatientMapper.toResponseDTO(rendezVous.getPatient());
        HopitalResponseDTO hopitalDTO = HopitalMapper.toResponseDTO(rendezVous.getHopital());

        response.setPatient(patientDTO);
        response.setHopital(hopitalDTO);

        return response;
    }
}