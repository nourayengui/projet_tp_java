package com.maintenance.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Classe Demande (Noura).
 * Contient uniquement ce qui concerne la demande elle-même.
 * - technicien / date planifiée                -> classe Intervention (Nourhene)
 * - cause / action / durée réelle              -> classe CompteRendu (Abderrahmen)
 *
 * Le statut ne se modifie QUE par les méthodes de transition ci-dessous,
 * pour que les règles de gestion soient toujours respectées.
 */
@Entity
@Table(name = "demande")
public class Demande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idDemande;

    @Column(nullable = false)
    private String description;

    @ManyToOne(optional = false)
    @JoinColumn(name = "equipement_id")
    private Equipement equipement;          // Koussay

    @ManyToOne(optional = false)
    @JoinColumn(name = "demandeur_id")
    private Utilisateur demandeur;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Categorie categorie;            // = compétence requise

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priorite priorite;

    @Column(name = "duree_estimee", nullable = false)
    private int dureeEstimee;               // 1 à 8 heures

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Statut statut = Statut.OUVERTE;

    @Column(name = "date_signalement", nullable = false)
    private LocalDate dateSignalement;

    protected Demande() { }   // requis par JPA

    public Demande(String description, Equipement equipement, Utilisateur demandeur,
                   Categorie categorie, Priorite priorite,
                   int dureeEstimee, LocalDate dateSignalement) {
        verifierDuree(dureeEstimee);
        if (categorie == null) throw new IllegalArgumentException("La catégorie est obligatoire.");
        if (priorite == null) throw new IllegalArgumentException("La priorité est obligatoire.");
        this.description = description;
        this.equipement = equipement;
        this.demandeur = demandeur;
        this.categorie = categorie;
        this.priorite = priorite;
        this.dureeEstimee = dureeEstimee;
        this.dateSignalement = (dateSignalement != null) ? dateSignalement : LocalDate.now();
        this.statut = Statut.OUVERTE;
    }

    private static void verifierDuree(int duree) {
        if (duree < 1 || duree > 8) {
            throw new IllegalArgumentException(
                "Durée estimée invalide (" + duree + " h) : elle doit être comprise entre 1 et 8 heures.");
        }
    }

    // score = poids x (1 + jours d'attente)
    public int calculerScore(LocalDate jourPlanifie) {
        long joursAttente = ChronoUnit.DAYS.between(dateSignalement, jourPlanifie);
        return (int) (priorite.getPoids() * (1 + joursAttente));
    }

    // planifiable = ouverte et signalée au plus tard ce jour-là
    public boolean estPlanifiable(LocalDate jour) {
        return statut == Statut.OUVERTE && !dateSignalement.isAfter(jour);
    }

    // OUVERTE -> ASSIGNEE (appelée quand une Intervention est créée)
    public void marquerAssignee() {
        if (statut != Statut.OUVERTE) {
            throw new IllegalStateException(
                "Changement de statut non autorisé : seule une demande ouverte peut être affectée"
                + " (statut actuel : " + statut + ").");
        }
        statut = Statut.ASSIGNEE;
    }

    // ASSIGNEE -> EN_COURS
    public void marquerEnCours() {
        if (statut != Statut.ASSIGNEE) {
            throw new IllegalStateException(
                "Changement de statut non autorisé : la demande n'est pas assignée.");
        }
        statut = Statut.EN_COURS;
    }

    // EN_COURS -> TERMINEE (refusé sans compte rendu)
    public void marquerTerminee(boolean compteRenduFourni) {
        if (statut != Statut.EN_COURS) {
            throw new IllegalStateException(
                "Changement de statut non autorisé : la demande n'est pas en cours.");
        }
        if (!compteRenduFourni) {
            throw new IllegalStateException(
                "Compte rendu obligatoire pour terminer l'intervention.");
        }
        statut = Statut.TERMINEE;
    }

    // demandeur : tant qu'ouverte ou assignée / responsable : tant que non terminée
    public void annuler(boolean estResponsable) {
        if (statut == Statut.TERMINEE || statut == Statut.ANNULEE) {
            throw new IllegalStateException(
                "Annulation impossible : la demande est déjà " + statut + ".");
        }
        if (!estResponsable && statut != Statut.OUVERTE && statut != Statut.ASSIGNEE) {
            throw new IllegalStateException(
                "Annulation refusée : une demande en cours ne peut être annulée que par le responsable.");
        }
        statut = Statut.ANNULEE;
    }

    // délai de résolution en jours (date de fin vient de Intervention / CompteRendu)
    public long calculerDelaiResolution(LocalDate dateFin) {
        return ChronoUnit.DAYS.between(dateSignalement, dateFin);
    }

    public boolean estDansLeDelai(LocalDate dateFin) {
        return calculerDelaiResolution(dateFin) <= priorite.getDelaiMaxJours();
    }

    public boolean appartientA(Utilisateur u) {
        return u != null && demandeur.getIdUtilisateur().equals(u.getIdUtilisateur());
    }

    // getters / setters
    public Long getIdDemande() { return idDemande; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Equipement getEquipement() { return equipement; }
    public void setEquipement(Equipement equipement) { this.equipement = equipement; }
    public Utilisateur getDemandeur() { return demandeur; }
    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }
    public Priorite getPriorite() { return priorite; }
    public void setPriorite(Priorite priorite) { this.priorite = priorite; }
    public int getDureeEstimee() { return dureeEstimee; }
    public void setDureeEstimee(int dureeEstimee) { verifierDuree(dureeEstimee); this.dureeEstimee = dureeEstimee; }
    public Statut getStatut() { return statut; }
    public LocalDate getDateSignalement() { return dateSignalement; }
    public void setDateSignalement(LocalDate d) { if (d != null) this.dateSignalement = d; }
}
