package com.mbemnova.epidemie_spring.controllers;

import com.mbemnova.epidemie_spring.dto.PatientRequestDTO;
import com.mbemnova.epidemie_spring.dto.PatientResponseDTO;
import com.mbemnova.epidemie_spring.services.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Patients", description = "Gestion des patients enregistrés pour la campagne")
public class PatientController {

    private final PatientService patientService;

    @Operation(summary = "Créer un patient", description = "Enregistre une nouvelle personne pour la campagne de dépistage.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Patient créé avec succès",
                    content = @Content(schema = @Schema(implementation = PatientResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    public ResponseEntity<PatientResponseDTO> creerPatient(@Valid @RequestBody PatientRequestDTO dto) {
        PatientResponseDTO response = patientService.creerPatient(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Récupérer tous les patients", description = "Liste de tous les patients enregistrés.")
    @GetMapping
    public List<PatientResponseDTO> getAllPatients() {
        return patientService.getAllPatients();
    }

    @Operation(summary = "Récupérer un patient par ID", description = "Retourne les informations d'un patient spécifique.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Patient trouvé"),
            @ApiResponse(responseCode = "404", description = "Patient non trouvé")
    })
    @GetMapping("/{id}")
    public PatientResponseDTO getPatientById(@Parameter(description = "ID du patient") @PathVariable Long id) {
        return patientService.getPatientById(id);
    }
}