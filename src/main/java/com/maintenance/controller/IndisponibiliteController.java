package com.maintenance.controller;

import com.maintenance.model.Indisponibilite;
import com.maintenance.service.IndisponibiliteService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/indisponibilites")
public class IndisponibiliteController {

    private final IndisponibiliteService service;

    public IndisponibiliteController(IndisponibiliteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Indisponibilite> lister() { return service.lister(); }

    @GetMapping("/technicien/{id}")
    public List<Indisponibilite> parTechnicien(@PathVariable Long id) {
        return service.parTechnicien(id);
    }

    @GetMapping("/technicien/{id}/disponible")
    public boolean estDisponible(@PathVariable Long id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.estDisponible(id, date);
    }

    @PostMapping
    public Indisponibilite ajouter(@Valid @RequestBody Indisponibilite i) {
        return service.ajouter(i);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) { service.supprimer(id); }
}
