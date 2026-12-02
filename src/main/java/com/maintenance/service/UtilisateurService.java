package com.maintenance.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.maintenance.dao.UtilisateurDAO;
import com.maintenance.model.Utilisateur;

/**
 * Gestion des comptes (Sirine Jaraya) : création, modification, suppression.
 * Les mots de passe sont toujours hachés avec BCrypt avant d'être enregistrés.
 */
@Service
@Transactional
public class UtilisateurService {

    public record UtilisateurRequest(String prenom, String nom, String email,
                                     String motDePasse, Utilisateur.Role role) { }

    private final UtilisateurDAO utilisateurDAO;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurService(UtilisateurDAO utilisateurDAO, PasswordEncoder passwordEncoder) {
        this.utilisateurDAO = utilisateurDAO;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<Utilisateur> lister(Utilisateur.Role role) {
        return (role == null) ? utilisateurDAO.findAllByOrderByPrenomAsc()
                              : utilisateurDAO.findByRole(role).stream()
                                    .sorted((a, b) -> a.getPrenom().compareToIgnoreCase(b.getPrenom()))
                                    .toList();
    }

    @Transactional(readOnly = true)
    public Utilisateur trouver(Long id) {
        return utilisateurDAO.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Utilisateur " + id + " introuvable."));
    }

    public Utilisateur creer(UtilisateurRequest r) {
        verifierChamps(r);
        if (r.motDePasse() == null || r.motDePasse().length() < 4) {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 4 caractères.");
        }
        String email = r.email().trim().toLowerCase();
        if (utilisateurDAO.existsByEmail(email)) {
            throw new IllegalStateException("Un compte existe déjà avec l'email " + email + ".");
        }
        return utilisateurDAO.save(new Utilisateur(r.prenom().trim(), r.nom().trim(), email,
                passwordEncoder.encode(r.motDePasse()), r.role()));
    }

    public Utilisateur modifier(Long id, UtilisateurRequest r) {
        verifierChamps(r);
        Utilisateur u = trouver(id);
        String email = r.email().trim().toLowerCase();
        utilisateurDAO.findByEmail(email)
                .filter(autre -> !autre.getIdUtilisateur().equals(id))
                .ifPresent(autre -> {
                    throw new IllegalStateException("Un compte existe déjà avec l'email " + email + ".");
                });
        u.setPrenom(r.prenom().trim());
        u.setNom(r.nom().trim());
        u.setEmail(email);
        u.setRole(r.role());
        if (r.motDePasse() != null && !r.motDePasse().isBlank()) {   // vide = mot de passe inchangé
            u.setMotDePasse(passwordEncoder.encode(r.motDePasse()));
        }
        return u;
    }

    public void supprimer(Long id) {
        utilisateurDAO.delete(trouver(id));
    }

    private static void verifierChamps(UtilisateurRequest r) {
        if (r.prenom() == null || r.prenom().isBlank()) throw new IllegalArgumentException("Le prénom est obligatoire.");
        if (r.nom() == null || r.nom().isBlank()) throw new IllegalArgumentException("Le nom est obligatoire.");
        if (r.email() == null || !r.email().contains("@")) throw new IllegalArgumentException("Email invalide.");
        if (r.role() == null) throw new IllegalArgumentException("Le rôle est obligatoire.");
    }
}
