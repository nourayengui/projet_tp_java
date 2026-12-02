package com.maintenance.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maintenance.model.Utilisateur;

/** Accès aux utilisateurs (Sirine Jaraya). */
public interface UtilisateurDAO extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Utilisateur> findByRole(Utilisateur.Role role);

    List<Utilisateur> findAllByOrderByPrenomAsc();
}
