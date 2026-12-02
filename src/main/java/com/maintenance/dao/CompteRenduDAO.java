package com.maintenance.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maintenance.model.CompteRendu;
import com.maintenance.model.Intervention;

/** TODO (Abderrahmen) : compléter si besoin. */
public interface CompteRenduDAO extends JpaRepository<CompteRendu, Long> {

    Optional<CompteRendu> findByIntervention(Intervention intervention);
}
