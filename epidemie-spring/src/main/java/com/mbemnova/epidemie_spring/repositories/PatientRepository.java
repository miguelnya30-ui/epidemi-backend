package com.mbemnova.epidemie_spring.repositories;

import com.mbemnova.epidemie_spring.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
}
