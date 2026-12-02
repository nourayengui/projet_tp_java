package com.maintenance.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.maintenance.model.Equipement;
import com.maintenance.service.EquipementService;

/**
 * API REST des équipements (Koussay) — remplace EquipementServlet.
 * Mêmes URL et mêmes réponses JSON qu'avant, donc equipements.js marche sans changement :
 *   GET    /api/equipements        -> liste
 *   GET    /api/equipements/{id}   -> un équipement
 *   POST   /api/equipements        -> ajout     (paramètres designation, lieu)
 *   PUT    /api/equipements/{id}   -> modification
 *   DELETE /api/equipements/{id}   -> suppression
 * Spring convertit automatiquement les objets en JSON (plus besoin de toJson / escapeJson).
 */
@RestController
@RequestMapping("/api/equipements")
public class EquipementController {

    private final EquipementService equipementService;

    public EquipementController(EquipementService equipementService) {
        this.equipementService = equipementService;
    }

    @GetMapping
    public List<Equipement> lister() {
        return equipementService.getAllEquipements();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> consulter(@PathVariable int id) {
        Equipement equipement = equipementService.getEquipementById(id);
        if (equipement == null) {
            return erreur(HttpStatus.NOT_FOUND, "Équipement introuvable.");
        }
        return ResponseEntity.ok(equipement);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> ajouter(@RequestParam(required = false) String designation,
                                                       @RequestParam(required = false) String lieu) {
        equipementService.ajouterEquipement(designation, lieu);
        return succes(HttpStatus.CREATED, "Équipement ajouté avec succès.");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> modifier(@PathVariable int id,
                                                        @RequestParam(required = false) String designation,
                                                        @RequestParam(required = false) String lieu) {
        equipementService.modifierEquipement(id, designation, lieu);
        return succes(HttpStatus.OK, "Équipement modifié avec succès.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> supprimer(@PathVariable int id) {
        equipementService.supprimerEquipement(id);
        return succes(HttpStatus.OK, "Équipement supprimé avec succès.");
    }

    /* ---------- Erreurs : même format {"success":false,"message":"..."} qu'avant ---------- */

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> badRequest(IllegalArgumentException e) {
        return erreur(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>> conflit(IllegalStateException e) {
        return erreur(HttpStatus.CONFLICT, e.getMessage());
    }

    private static ResponseEntity<Map<String, Object>> succes(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Map.of("success", true, "message", message));
    }

    private static ResponseEntity<Map<String, Object>> erreur(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Map.of("success", false, "message", message));
    }
}
