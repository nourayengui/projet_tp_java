package com.maintenance.service;

import com.maintenance.dao.CompetenceDAO;
import com.maintenance.model.Competence;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CompetenceService {

    private final CompetenceDAO dao;

    public CompetenceService(CompetenceDAO dao) {
        this.dao = dao;
    }

    public List<Competence> lister() { return dao.findAll(); }

    public List<Competence> parTechnicien(Long technicienId) {
        return dao.findByTechnicienId(technicienId);
    }

    public Competence ajouter(Competence c) { return dao.save(c); }

    public Competence modifier(Long id, Competence c) {
        c.setId(id);
        return dao.save(c);
    }

    public void supprimer(Long id) { dao.deleteById(id); }
}
