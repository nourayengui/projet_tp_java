package com.maintenance.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maintenance.model.Indisponibilite;
import com.maintenance.model.Utilisateur;

public interface IndisponibiliteDAO extends JpaRepository<Indisponibilite, Long> {

    boolean existsByTechnicienAndDate(Utilisateur technicien, LocalDate date);

    List<Indisponibilite> findByTechnicien(Utilisateur technicien);

    List<Indisponibilite> findByDate(LocalDate date);
}
