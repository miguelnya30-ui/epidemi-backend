package com.mbemnova.epidemie_spring.controllers;

import com.mbemnova.epidemie_spring.dto.RendezVousRequestDTO;
import com.mbemnova.epidemie_spring.dto.RendezVousResponseDTO;
import com.mbemnova.epidemie_spring.services.RendezVousService;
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
import java.util.Map;

@RestController
@RequestMapping("/api/rendezvous")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Rendez-vous", description = "Gestion des rendez-vous de dépistage")
public class RendezVousController {

    private final RendezVousService rendezVousService;

    @Operation(summary = "Prendre un rendez-vous", description = "Crée un nouveau rendez-vous pour un patient dans un hôpital.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Rendez-vous créé avec succès",
                    content = @Content(schema = @Schema(implementation = RendezVousResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Données invalides (hôpital plein, conflit d'horaire, etc.)")
    })
    @PostMapping
    public ResponseEntity<RendezVousResponseDTO> creerRendezVous(@Valid @RequestBody RendezVousRequestDTO dto) {
        RendezVousResponseDTO response = rendezVousService.creerRendezVous(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Annuler un rendez-vous", description = "Passe le statut du rendez-vous à ANNULE et libère une place dans l'hôpital.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rendez-vous annulé avec succès"),
            @ApiResponse(responseCode = "400", description = "Rendez-vous déjà annulé ou inexistant")
    })
    @PutMapping("/{id}/annuler")
    public RendezVousResponseDTO annulerRendezVous(@Parameter(description = "ID du rendez-vous") @PathVariable Long id) {
        return rendezVousService.annulerRendezVous(id);
    }

    @Operation(summary = "Lister tous les rendez-vous", description = "Retourne la liste complète des rendez-vous avec les détails patient/hôpital.")
    @GetMapping
    public List<RendezVousResponseDTO> getAllRendezVous() {
        return rendezVousService.getAllRendezVous();
    }

    @Operation(summary = "Statistiques de la campagne", description = "Retourne le nombre de patients, d'hôpitaux et de rendez-vous totaux.")
    @GetMapping("/statistiques")
    public Map<String, Long> getStatistiques() {
        return rendezVousService.getStatistiques();
    }
}