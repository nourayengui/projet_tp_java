package com.maintenance.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.maintenance.dao.TechnicienCompetenceDAO;
import com.maintenance.dao.UtilisateurDAO;
import com.maintenance.model.Categorie;
import com.maintenance.model.Competence;
import com.maintenance.model.Utilisateur;
import com.maintenance.model.Utilisateur.Role;

/**
 * Au premier démarrage (table utilisateur vide), crée les comptes du scénario 1
 * avec le mot de passe « 1234 » (haché en BCrypt dans la base) :
 *   mehdi@maintenance.tn (responsable)
 *   samir@ / hela@ / walid@maintenance.tn (techniciens, avec leurs compétences)
 *   rania@ / anis@ / sarra@maintenance.tn (demandeurs)
 * Les équipements et les demandes se créent ensuite depuis l'interface.
 */
@Component
public class DonneesInitiales implements CommandLineRunner {

    public static final String MOT_DE_PASSE_DEMO = "1234";

    private final UtilisateurDAO utilisateurDAO;
    private final TechnicienCompetenceDAO competenceDAO;
    private final PasswordEncoder passwordEncoder;

    public DonneesInitiales(UtilisateurDAO utilisateurDAO, TechnicienCompetenceDAO competenceDAO,
                            PasswordEncoder passwordEncoder) {
        this.utilisateurDAO = utilisateurDAO;
        this.competenceDAO = competenceDAO;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (utilisateurDAO.count() > 0) {
            return;   // déjà initialisé
        }
        creer("Mehdi", Role.RESPONSABLE);
        technicien("Samir", Categorie.RESEAU, Categorie.MATERIEL);
        technicien("Hela", Categorie.MATERIEL, Categorie.LOGICIEL);
        technicien("Walid", Categorie.LOGICIEL);
        creer("Rania", Role.DEMANDEUR);
        creer("Anis", Role.DEMANDEUR);
        creer("Sarra", Role.DEMANDEUR);
    }

    private Utilisateur creer(String prenom, Role role) {
        String email = prenom.toLowerCase() + "@maintenance.tn";
        return utilisateurDAO.save(new Utilisateur(prenom, "Test", email,
                passwordEncoder.encode(MOT_DE_PASSE_DEMO), role));
    }

    private void technicien(String prenom, Categorie... competences) {
        Utilisateur t = creer(prenom, Role.TECHNICIEN);
        for (Categorie c : List.of(competences)) {
            competenceDAO.save(new Competence(t, c));
        }
    }
}
