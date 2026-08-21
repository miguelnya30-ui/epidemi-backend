package com.mbemnova.epidemie_spring.repositories;

import com.mbemnova.epidemie_spring.entities.Hopital;
import com.mbemnova.epidemie_spring.entities.RendezVous;
import com.mbemnova.epidemie_spring.enums.StatutRendezVous;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {

    // Compter les rendez-vous actifs d'un hôpital
    long countByHopitalAndStatut(Hopital hopital, StatutRendezVous statut);
    // SQL : SELECT COUNT(*) FROM rendez_vous WHERE hopital_id = ? AND statut = ?

    // Vérifier l'existence d'un conflit d'horaire
    boolean existsByHopitalAndDateAndHeureAndStatut(
            Hopital hopital, LocalDate date, LocalTime heure, StatutRendezVous statut
    );
    // SQL : SELECT EXISTS(SELECT 1 FROM rendez_vous WHERE hopital_id = ? AND date = ? AND heure = ? AND statut = ?)

    // Récupérer tous les rendez-vous actifs d'un hôpital
    List<RendezVous> findByHopitalAndStatut(Hopital hopital, StatutRendezVous statut);
    // SQL : SELECT * FROM rendez_vous WHERE hopital_id = ? AND statut = ?

    // Compter tous les rendez-vous (pour les statistiques)
    long count();
    // SQL : SELECT COUNT(*) FROM rendez_vous
}
