package com.maintenance.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Jour où un technicien est indisponible (congé, formation) :
 * il ne reçoit aucune intervention ce jour-là.
 * TODO (responsable des indisponibilités) : compléter si besoin.
 */
@Entity
@Table(name = "indisponibilite")
public class Indisponibilite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idIndisponibilite;

    @ManyToOne(optional = false)
    @JoinColumn(name = "technicien_id")
    private Utilisateur technicien;

    @Column(name = "jour", nullable = false)
    private LocalDate date;

    @Column(length = 150)
    private String motif;

    protected Indisponibilite() { }

    public Indisponibilite(Utilisateur technicien, LocalDate date, String motif) {
        this.technicien = technicien;
        this.date = date;
        this.motif = motif;
    }

    public Long getIdIndisponibilite() { return idIndisponibilite; }
    public Utilisateur getTechnicien() { return technicien; }
    public LocalDate getDate() { return date; }
    public String getMotif() { return motif; }
}
