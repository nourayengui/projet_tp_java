package com.equipement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "equipement")
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEquipement;

    private String designation;

    private String lieu;

    // Constructeur vied obligatory pour JPA
    public Equipement() {
    }

    // Constructeur avec paramètres
    public Equipement(String designation, String lieu) {
        this.designation = designation;
        this.lieu = lieu;
    }

    // Getters et Setters

    public Long getIdEquipement() {
        return idEquipement;
    }

    public void setIdEquipement(Long idEquipement) {
        this.idEquipement = idEquipement;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    @Override
    public String toString() {
        return "Equipement{" +
                "idEquipement=" + idEquipement +
                ", designation='" + designation + '\'' +
                ", lieu='" + lieu + '\'' +
                '}';
    }
}
