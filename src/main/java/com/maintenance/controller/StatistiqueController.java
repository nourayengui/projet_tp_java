package com.maintenance.controller;

import com.maintenance.model.Statistique;
import com.maintenance.service.StatistiqueService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/statistiques")
public class StatistiqueController {

    private final StatistiqueService service;

    public StatistiqueController(StatistiqueService service) {
        this.service = service;
    }

    @GetMapping
    public List<Statistique> globales() { return service.globales(); }

    @GetMapping("/competences")
    public List<Statistique> competences() { return service.competencesParDomaine(); }

    @GetMapping("/indisponibilites")
    public List<Statistique> indisponibilites() { return service.indisponibilitesParTechnicien(); }
}
