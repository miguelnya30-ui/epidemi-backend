package com.mbemnova.epidemie_spring.repositories;

import com.mbemnova.epidemie_spring.entities.Hopital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository                                // Spring sait que c'est un bean
public interface HopitalRepository extends JpaRepository<Hopital, Long> {

    // 1. Méthode dérivée : Spring génère la requête automatiquement
    List<Hopital> findByLocalisation(String localisation);
    // SQL généré : SELECT * FROM hopitaux WHERE localisation = ?

    // 2. Méthode personnalisée avec JPQL
    @Query("SELECT h FROM Hopital h WHERE h.id NOT IN " +
            "(SELECT r.hopital.id FROM RendezVous r " +
            "WHERE r.statut = 'CONFIRME' " +
            "GROUP BY r.hopital.id " +
            "HAVING COUNT(r) >= h.capacite)")
    List<Hopital> findHopitauxDisponibles();
}
