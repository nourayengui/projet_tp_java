package com.equipement.controller;

import com.equipement.entity.Equipement;
import com.equipement.service.EquipementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/equipements")
@CrossOrigin(origins = "*")
public class EquipementController {

    private final EquipementService equipementService;

    public EquipementController(EquipementService equipementService) {
        this.equipementService = equipementService;
    }

    // GET : récupérer tous les équipements
    @GetMapping
    public ResponseEntity<List<Equipement>> getAllEquipements() {

        List<Equipement> equipements =
                equipementService.getAllEquipements();

        return ResponseEntity.ok(equipements);
    }

    // GET : récupérer un équipement par ID
    @GetMapping("/{id}")
    public ResponseEntity<Equipement> getEquipementById(
            @PathVariable Long id) {

        Optional<Equipement> equipement =
                equipementService.getEquipementById(id);

        if (equipement.isPresent()) {
            return ResponseEntity.ok(equipement.get());
        }

        return ResponseEntity.notFound().build();
    }

    // POST : ajouter un équipement
    @PostMapping
    public ResponseEntity<Equipement> addEquipement(
            @RequestBody Equipement equipement) {

        Equipement newEquipement =
                equipementService.addEquipement(equipement);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newEquipement);
    }

    // PUT : modifier un équipement
    @PutMapping("/{id}")
    public ResponseEntity<Equipement> updateEquipement(
            @PathVariable Long id,
            @RequestBody Equipement equipement) {

        Equipement updatedEquipement =
                equipementService.updateEquipement(id, equipement);

        if (updatedEquipement != null) {
            return ResponseEntity.ok(updatedEquipement);
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE : supprimer un équipement
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipement(
            @PathVariable Long id) {

        boolean deleted =
                equipementService.deleteEquipement(id);

        if (deleted) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
