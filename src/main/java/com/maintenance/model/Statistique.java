package com.maintenance.model;

public class Statistique {

    private String libelle;
    private long valeur;

    public Statistique() {}

    public Statistique(String libelle, long valeur) {
        this.libelle = libelle;
        this.valeur = valeur;
    }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public long getValeur() { return valeur; }
    public void setValeur(long valeur) { this.valeur = valeur; }
}
