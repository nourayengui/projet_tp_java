package com.maintenance.service;

import com.maintenance.dao.DemandeDAO;
import com.maintenance.dao.EquipementDAO;
import com.maintenance.model.Equipement;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EquipementService {

    private final EquipementDAO equipementDAO;
    private final DemandeDAO demandeDAO;

    // Spring injecte automatiquement les DAO (plus de "new EquipementDAO()")
    public EquipementService(EquipementDAO equipementDAO, DemandeDAO demandeDAO) {
        this.equipementDAO = equipementDAO;
        this.demandeDAO = demandeDAO;
    }


    // Lister les équipements
    @Transactional(readOnly = true)
    public List<Equipement> getAllEquipements() {
        return equipementDAO.findAllByOrderByIdEquipementAsc();
    }


    // Chercher un équipement
    @Transactional(readOnly = true)
    public Equipement getEquipementById(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID équipement invalide."
            );
        }

        return equipementDAO.findById(id).orElse(null);
    }


    // Ajouter un équipement
    public Equipement ajouterEquipement(
            String designation,
            String lieu
    ) {

        // Règle métier 1
        if (designation == null || designation.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La désignation est obligatoire."
            );
        }

        // Règle métier 2
        if (lieu == null || lieu.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le lieu est obligatoire."
            );
        }

        designation = designation.trim();
        lieu = lieu.trim();

        // Règle métier 3 : longueur
        if (designation.length() > 100) {
            throw new IllegalArgumentException(
                    "La désignation ne doit pas dépasser 100 caractères."
            );
        }

        if (lieu.length() > 100) {
            throw new IllegalArgumentException(
                    "Le lieu ne doit pas dépasser 100 caractères."
            );
        }

        Equipement equipement = new Equipement();

        equipement.setDesignation(designation);
        equipement.setLieu(lieu);

        return equipementDAO.save(equipement);
    }


    // Modifier un équipement
    public void modifierEquipement(
            int id,
            String designation,
            String lieu
    ) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID équipement invalide."
            );
        }

        if (designation == null || designation.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La désignation est obligatoire."
            );
        }

        if (lieu == null || lieu.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le lieu est obligatoire."
            );
        }

        designation = designation.trim();
        lieu = lieu.trim();

        if (!equipementDAO.existsById(id)) {
            throw new IllegalArgumentException(
                    "Équipement introuvable."
            );
        }

        if (designation.length() > 100) {
            throw new IllegalArgumentException(
                    "La désignation ne doit pas dépasser 100 caractères."
            );
        }

        if (lieu.length() > 100) {
            throw new IllegalArgumentException(
                    "Le lieu ne doit pas dépasser 100 caractères."
            );
        }

        Equipement equipement = equipementDAO.findById(id).orElseThrow();

        equipement.setDesignation(designation);
        equipement.setLieu(lieu);
        // JPA enregistre automatiquement la modification à la fin de la transaction
    }


    // Supprimer un équipement
    public void supprimerEquipement(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID équipement invalide."
            );
        }

        if (!equipementDAO.existsById(id)) {
            throw new IllegalArgumentException(
                    "Équipement introuvable."
            );
        }

        // Règle métier importante :
        // ne pas supprimer un équipement
        // qui possède déjà des demandes.
        if (demandeDAO.existsByEquipement(equipementDAO.getReferenceById(id))) {
            throw new IllegalStateException(
                    "Impossible de supprimer cet équipement : " +
                    "il possède déjà des demandes de maintenance."
            );
        }

        equipementDAO.deleteById(id);
    }
}
