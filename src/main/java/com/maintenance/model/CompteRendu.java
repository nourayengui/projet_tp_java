package com.maintenance.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Compte rendu obligatoire pour terminer une intervention (Abderrahmen) :
 * cause de la panne, action réalisée, durée réelle.
 * TODO (Abderrahmen) : compléter (date de fin, formulaire, controller).
 */
@Entity
@Table(name = "compte_rendu")
public class CompteRendu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idCompteRendu;

    @JsonIgnore
    @OneToOne(optional = false)
    @JoinColumn(name = "intervention_id", unique = true)
    private Intervention intervention;

    @Column(nullable = false)
    private String cause;

    @Column(name = "action_realisee", nullable = false)
    private String actionRealisee;

    @Column(name = "duree_reelle", nullable = false)
    private int dureeReelle;

    protected CompteRendu() { }

    public CompteRendu(Intervention intervention, String cause, String actionRealisee, int dureeReelle) {
        this.intervention = intervention;
        this.cause = cause;
        this.actionRealisee = actionRealisee;
        this.dureeReelle = dureeReelle;
    }

    /** Utilisé par Intervention.terminer() : sans compte rendu complet, la fin est refusée. */
    public boolean estIncomplet() {
        return cause == null || cause.isBlank()
            || actionRealisee == null || actionRealisee.isBlank()
            || dureeReelle <= 0;
    }

    public Long getIdCompteRendu() { return idCompteRendu; }
    public Intervention getIntervention() { return intervention; }
    public String getCause() { return cause; }
    public String getActionRealisee() { return actionRealisee; }
    public int getDureeReelle() { return dureeReelle; }
}
