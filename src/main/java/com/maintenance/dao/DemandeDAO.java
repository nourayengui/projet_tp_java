package com.maintenance.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maintenance.model.Demande;
import com.maintenance.model.Equipement;
import com.maintenance.model.Statut;
import com.maintenance.model.Utilisateur;

/** Accès aux demandes (Noura). Spring Data génère les requêtes à partir des noms de méthodes. */
public interface DemandeDAO extends JpaRepository<Demande, Long> {

    /** Demandes ouvertes signalées au plus tard le jour planifié (planification). */
    List<Demande> findByStatutAndDateSignalementLessThanEqual(Statut statut, LocalDate jour);

    /** Un demandeur ne voit que ses demandes. */
    List<Demande> findByDemandeurOrderByIdDemandeAsc(Utilisateur demandeur);

    List<Demande> findByStatutOrderByIdDemandeAsc(Statut statut);

    List<Demande> findAllByOrderByIdDemandeAsc();

    /** Un équipement qui a des demandes ne peut pas être supprimé (EquipementService). */
    boolean existsByEquipement(Equipement equipement);
}
