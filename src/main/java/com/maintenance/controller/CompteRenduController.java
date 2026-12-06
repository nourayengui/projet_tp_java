package com.maintenance.controller;

import com.maintenance.model.Competence;
import com.maintenance.service.CompetenceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/competences")
public class CompetenceController {

    private final CompetenceService service;

    public CompetenceController(CompetenceService service) {
        this.service = service;
    }

    @GetMapping
    public List<Competence> lister() { return service.lister(); }

    @GetMapping("/technicien/{id}")
    public List<Competence> parTechnicien(@PathVariable Long id) {
        return service.parTechnicien(id);
    }

    @PostMapping
    public Competence ajouter(@Valid @RequestBody Competence c) { return service.ajouter(c); }

    @PutMapping("/{id}")
    public Competence modifier(@PathVariable Long id, @Valid @RequestBody Competence c) {
        return service.modifier(id, c);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) { service.supprimer(id); }
}
