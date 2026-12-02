package com.maintenance.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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

import com.maintenance.model.Demande;
import com.maintenance.model.Priorite;
import com.maintenance.model.Statut;
import com.maintenance.model.Utilisateur;
import com.maintenance.service.DemandeService;

/**
 * API REST des demandes d'intervention (Noura).
 * L'utilisateur connecté est fourni par Spring Security (@AuthenticationPrincipal).
 */
@RestController
@RequestMapping("/api/demandes")
public class DemandeController {

    private final DemandeService service;

    public DemandeController(DemandeService service) {
        this.service = service;
    }

    /** GET /api/demandes  ou  GET /api/demandes?statut=OUVERTE */
    @GetMapping
    public List<Demande> lister(@AuthenticationPrincipal Utilisateur acteur,
                                @RequestParam(required = false) Statut statut) {
        return service.lister(acteur, statut);
    }

    @GetMapping("/{id}")
    public Demande consulter(@PathVariable Long id, @AuthenticationPrincipal Utilisateur acteur) {
        Demande d = service.trouver(id);
        if (!acteur.estResponsable() && !d.appartientA(acteur)) {
            throw new SecurityException("Accès refusé : cette demande ne vous appartient pas.");
        }
        return d;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Demande creer(@RequestBody DemandeRequest req, @AuthenticationPrincipal Utilisateur acteur) {
        return service.creer(req, acteur);
    }

    @PutMapping("/{id}")
    public Demande modifier(@PathVariable Long id, @RequestBody DemandeRequest req,
                            @AuthenticationPrincipal Utilisateur acteur) {
        return service.modifier(id, req, acteur);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id, @AuthenticationPrincipal Utilisateur acteur) {
        service.supprimer(id, acteur);
    }

    @PostMapping("/{id}/annuler")
    public Demande annuler(@PathVariable Long id, @AuthenticationPrincipal Utilisateur acteur) {
        return service.annuler(id, acteur);
    }

    @PutMapping("/{id}/priorite")
    public Demande changerPriorite(@PathVariable Long id, @RequestBody Map<String, String> body,
                                   @AuthenticationPrincipal Utilisateur acteur) {
        String p = body.get("priorite");
        return service.changerPriorite(id, p == null ? null : Priorite.valueOf(p), acteur);
    }
}
