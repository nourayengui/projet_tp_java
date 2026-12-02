package com.maintenance.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maintenance.model.Categorie;
import com.maintenance.model.Competence;
import com.maintenance.model.Utilisateur;

/** Compétences des techniciens (une ligne par technicien et catégorie). */
public interface TechnicienCompetenceDAO extends JpaRepository<Competence, Long> {

    boolean existsByTechnicienAndCategorie(Utilisateur technicien, Categorie categorie);

    List<Competence> findByTechnicien(Utilisateur technicien);
}
