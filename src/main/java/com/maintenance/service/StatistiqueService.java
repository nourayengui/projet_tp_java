package com.maintenance.service;

import com.maintenance.dao.StatistiqueDAO;
import com.maintenance.model.Statistique;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StatistiqueService {

    private final StatistiqueDAO dao;

    public StatistiqueService(StatistiqueDAO dao) {
        this.dao = dao;
    }

    public List<Statistique> globales() {
        return List.of(
                new Statistique("demandes", dao.compter("Demande")),
                new Statistique("interventions", dao.compter("Intervention")),
                new Statistique("competences", dao.compter("Competence")),
                new Statistique("indisponibilites", dao.compter("Indisponibilite"))
        );
    }

    public List<Statistique> competencesParDomaine() {
        return dao.competencesParDomaine();
    }

    public List<Statistique> indisponibilitesParTechnicien() {
        return dao.indisponibilitesParTechnicien();
    }
}
