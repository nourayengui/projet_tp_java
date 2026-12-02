package com.maintenance.model;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Utilisateur de l'application (Sirine Jaraya).
 * Un seul type d'entité pour les trois rôles : demandeur, technicien, responsable.
 * Implémente UserDetails pour que Spring Security puisse l'utiliser directement
 * (c'est ce qui permet d'écrire @AuthenticationPrincipal Utilisateur dans les controllers).
 */
@Entity
@Table(name = "utilisateur")
@JsonIgnoreProperties({ "motDePasse", "password", "username", "authorities",
        "accountNonExpired", "accountNonLocked", "credentialsNonExpired", "enabled" })
public class Utilisateur implements UserDetails {

    public enum Role { DEMANDEUR, TECHNICIEN, RESPONSABLE }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long idUtilisateur;

    @Column(nullable = false, length = 100)
    private String prenom;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    /** Toujours haché (BCrypt), jamais en clair. Jamais renvoyé en JSON. */
    @Column(name = "mot_de_passe", nullable = false)
    private String motDePasse;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    protected Utilisateur() { }   // requis par JPA

    public Utilisateur(String prenom, String nom, String email, String motDePasseHache, Role role) {
        this.prenom = prenom;
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasseHache;
        this.role = role;
    }

    public boolean estResponsable() { return role == Role.RESPONSABLE; }
    public boolean estTechnicien()  { return role == Role.TECHNICIEN; }
    public boolean estDemandeur()   { return role == Role.DEMANDEUR; }

    /* ---------- Spring Security ---------- */

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getPassword() { return motDePasse; }

    @Override
    public String getUsername() { return email; }

    /* ---------- Getters / setters ---------- */

    public Long getIdUtilisateur() { return idUtilisateur; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasseHache) { this.motDePasse = motDePasseHache; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}
