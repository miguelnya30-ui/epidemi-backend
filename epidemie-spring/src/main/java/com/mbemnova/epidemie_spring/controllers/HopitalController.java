package com.mbemnova.epidemie_spring.controllers;

import com.mbemnova.epidemie_spring.dto.HopitalRequestDTO;
import com.mbemnova.epidemie_spring.dto.HopitalResponseDTO;
import com.mbemnova.epidemie_spring.services.HopitalService;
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
@RequestMapping("/api/hopitaux")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Hôpitaux", description = "Gestion des hôpitaux participants à la riposte")
public class HopitalController {

    private final HopitalService hopitalService;
    private final PatientService patientService;

    @Operation(summary = "Créer un hôpital", description = "Enregistre un nouvel hôpital pour la campagne de dépistage.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Hôpital créé avec succès",
                    content = @Content(schema = @Schema(implementation = HopitalResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    public ResponseEntity<HopitalResponseDTO> creerHopital(@Valid @RequestBody HopitalRequestDTO dto) {
        HopitalResponseDTO response = hopitalService.creerHopital(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Récupérer tous les hôpitaux", description = "Liste de tous les hôpitaux enregistrés.")
    @GetMapping
    public List<HopitalResponseDTO> getAllHopitaux() {
        return hopitalService.getAllHopitaux();
    }

    @Operation(summary = "Récupérer un hôpital par ID", description = "Retourne les informations d'un hôpital spécifique.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hôpital trouvé"),
            @ApiResponse(responseCode = "404", description = "Hôpital non trouvé")
    })
    @GetMapping("/{id}")
    public HopitalResponseDTO getHopitalById(@Parameter(description = "ID de l'hôpital") @PathVariable Long id) {
        return hopitalService.getHopitalById(id);
    }

    @Operation(summary = "Hôpitaux disponibles pour un patient",
            description = "Retourne la liste des hôpitaux disponibles (non pleins) pour un patient donné, en priorisant sa localisation.")
    @GetMapping("/disponibles/{patientId}")
    public List<HopitalResponseDTO> getHopitauxDisponibles(@Parameter(description = "ID du patient") @PathVariable Long patientId) {
        var patient = patientService.getPatientEntity(patientId);
        return hopitalService.getHopitauxDisponiblesPourPatient(patient);
    }
}