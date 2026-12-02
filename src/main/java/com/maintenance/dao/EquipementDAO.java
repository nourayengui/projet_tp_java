package com.maintenance.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maintenance.model.Equipement;

/**
 * Accès aux équipements (Koussay).
 * Avant : JDBC à la main (SELECT/INSERT/UPDATE/DELETE).
 * Maintenant : Spring Data JPA fournit findAll, findById, save, existsById, deleteById.
 */
public interface EquipementDAO extends JpaRepository<Equipement, Integer> {

    List<Equipement> findAllByOrderByIdEquipementAsc();
}
