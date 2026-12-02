package com.maintenance.model;

import jakarta.persistence.Column;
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
    @Column(name = "id")
    private int idEquipement;

    @Column(nullable = false, length = 150)
    private String designation;

    @Column(nullable = false, length = 150)
    private String lieu;

    public Equipement() {
    }

    public Equipement(int idEquipement, String designation, String lieu) {
        this.idEquipement = idEquipement;
        this.designation = designation;
        this.lieu = lieu;
    }

    public int getIdEquipement() {
        return idEquipement;
    }

    public String getDesignation() {
        return designation;
    }

    public String getLieu() {
        return lieu;
    }

    public void setIdEquipement(int idEquipement) {
        this.idEquipement = idEquipement;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }
}
