package com.maintenance.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.maintenance.controller.DemandeRequest;
import com.maintenance.dao.DemandeDAO;
import com.maintenance.dao.EquipementDAO;
import com.maintenance.model.Demande;
import com.maintenance.model.Equipement;
import com.maintenance.model.Priorite;
import com.maintenance.model.Statut;
import com.maintenance.model.Utilisateur;

/**
 * Service Demande (Noura) : règles de gestion des demandes d'intervention.
 * Les données sont en base MySQL via DemandeDAO.
 */
@Service
@Transactional
public class DemandeService {

    private final DemandeDAO demandeDAO;
    private final EquipementDAO equipementDAO;

    public DemandeService(DemandeDAO demandeDAO, EquipementDAO equipementDAO) {
        this.demandeDAO = demandeDAO;
        this.equipementDAO = equipementDAO;
    }

    /** Le responsable voit tout, un demandeur ne voit que ses demandes. */
    @Transactional(readOnly = true)
    public List<Demande> lister(Utilisateur acteur, Statut statut) {
        List<Demande> demandes;
        if (acteur.estResponsable()) {
            demandes = (statut == null) ? demandeDAO.findAllByOrderByIdDemandeAsc()
                                        : demandeDAO.findByStatutOrderByIdDemandeAsc(statut);
        } else {
            demandes = demandeDAO.findByDemandeurOrderByIdDemandeAsc(acteur).stream()
                    .filter(d -> statut == null || d.getStatut() == statut)
                    .toList();
        }
        return demandes;
    }

    public Demande creer(DemandeRequest r, Utilisateur demandeur) {
        if (demandeur.estTechnicien()) {
            throw new SecurityException("Un technicien ne peut pas signaler de demande.");
        }
        Demande d = new Demande(description(r), equipement(r), demandeur,
                r.categorie(), r.priorite(), r.dureeEstimee(), r.dateSignalement());
        // TODO (notifications) : envoyer un mail au responsable « demande reçue »
        return demandeDAO.save(d);
    }

    public Demande modifier(Long id, DemandeRequest r, Utilisateur acteur) {
        Demande d = trouver(id);
        verifierProprietaire(d, acteur);
        if (d.getStatut() != Statut.OUVERTE) {
            throw new IllegalStateException("Modification refusée : seule une demande ouverte peut être modifiée.");
        }
        if (r.categorie() == null || r.priorite() == null) {
            throw new IllegalArgumentException("La catégorie et la priorité sont obligatoires.");
        }
        d.setDureeEstimee(r.dureeEstimee());
        d.setDescription(description(r));
        d.setEquipement(equipement(r));
        d.setCategorie(r.categorie());
        d.setPriorite(r.priorite());
        d.setDateSignalement(r.dateSignalement());
        return d;   // enregistré automatiquement à la fin de la transaction
    }

    public void supprimer(Long id, Utilisateur acteur) {
        if (!acteur.estResponsable()) {
            throw new SecurityException("Suppression réservée au responsable.");
        }
        demandeDAO.delete(trouver(id));
    }

    public Demande annuler(Long id, Utilisateur acteur) {
        Demande d = trouver(id);
        verifierProprietaire(d, acteur);
        d.annuler(acteur.estResponsable());
        return d;
    }

    public Demande changerPriorite(Long id, Priorite p, Utilisateur acteur) {
        if (!acteur.estResponsable()) {
            throw new SecurityException("Changement de priorité réservé au responsable.");
        }
        if (p == null) {
            throw new IllegalArgumentException("Priorité manquante.");
        }
        Demande d = trouver(id);
        d.setPriorite(p);
        return d;
    }

    @Transactional(readOnly = true)
    public Demande trouver(Long id) {
        return demandeDAO.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Demande D" + id + " introuvable."));
    }

    /* ---------- Méthodes internes ---------- */

    private void verifierProprietaire(Demande d, Utilisateur acteur) {
        if (!acteur.estResponsable() && !d.appartientA(acteur)) {
            throw new SecurityException("Accès refusé : cette demande ne vous appartient pas.");
        }
    }

    private static String description(DemandeRequest r) {
        if (r.description() == null || r.description().isBlank()) {
            throw new IllegalArgumentException("La description est obligatoire.");
        }
        return r.description().trim();
    }

    private Equipement equipement(DemandeRequest r) {
        if (r.equipementId() == null) {
            throw new IllegalArgumentException("L'équipement est obligatoire.");
        }
        return equipementDAO.findById(r.equipementId())
                .orElseThrow(() -> new IllegalArgumentException("Équipement " + r.equipementId() + " introuvable."));
    }
}
