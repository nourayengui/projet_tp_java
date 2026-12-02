package com.maintenance.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maintenance.model.Utilisateur;

/**
 * Remplace LoginServlet (Sirine Jaraya).
 * La connexion elle-même est gérée par Spring Security (voir SecurityConfig) :
 *   GET  /login   -> page de connexion
 *   POST /login   -> vérifie email + mot de passe (BCrypt) avec AuthService
 *   POST /logout  -> déconnexion
 * Ce controller donne au front l'utilisateur connecté.
 * TODO (Sirine) : page de connexion personnalisée si vous le souhaitez.
 */
@RestController
public class LoginController {

    /** GET /api/me -> {idUtilisateur, prenom, nom, email, role} */
    @GetMapping("/api/me")
    public Utilisateur moi(@AuthenticationPrincipal Utilisateur utilisateur) {
        return utilisateur;
    }
}
