package com.maintenance.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.maintenance.model.Utilisateur;
import com.maintenance.service.UtilisateurService;
import com.maintenance.service.UtilisateurService.UtilisateurRequest;

/**
 * API REST des utilisateurs (Sirine Jaraya) — remplace UtilisateurServlet.
 *   GET    /api/utilisateur                  -> tous les comptes
 *   GET    /api/utilisateur?role=TECHNICIEN  -> les techniciens (utilisé par la planification)
 *   POST / PUT / DELETE                      -> réservé au responsable (voir SecurityConfig)
 * Le mot de passe n'est jamais renvoyé dans le JSON.
 */
@RestController
@RequestMapping("/api/utilisateur")
public class UtilisateurController {

    private final UtilisateurService service;

    public UtilisateurController(UtilisateurService service) {
        this.service = service;
    }

    @GetMapping
    public List<Utilisateur> lister(@RequestParam(required = false) Utilisateur.Role role) {
        return service.lister(role);
    }

    @GetMapping("/{id}")
    public Utilisateur consulter(@PathVariable Long id) {
        return service.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Utilisateur creer(@RequestBody UtilisateurRequest req) {
        return service.creer(req);
    }

    @PutMapping("/{id}")
    public Utilisateur modifier(@PathVariable Long id, @RequestBody UtilisateurRequest req) {
        return service.modifier(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        service.supprimer(id);
    }
}
