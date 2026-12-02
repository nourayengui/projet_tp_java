package com.maintenance.model;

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
 * Compétence d'un technicien : une ligne par (technicien, catégorie).
 * Un technicien peut avoir plusieurs compétences.
 * TODO (responsable des compétences) : compléter si besoin.
 */
@Entity
@Table(name = "competence")
public class Competence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idCompetence;

    @ManyToOne(optional = false)
    @JoinColumn(name = "technicien_id")
    private Utilisateur technicien;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Categorie categorie;

    protected Competence() { }

    public Competence(Utilisateur technicien, Categorie categorie) {
        this.technicien = technicien;
        this.categorie = categorie;
    }

    public Long getIdCompetence() { return idCompetence; }
    public Utilisateur getTechnicien() { return technicien; }
    public Categorie getCategorie() { return categorie; }
}
