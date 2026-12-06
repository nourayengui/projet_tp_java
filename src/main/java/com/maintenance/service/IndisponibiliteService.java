package com.maintenance.service;

import com.maintenance.dao.IndisponibiliteDAO;
import com.maintenance.model.Indisponibilite;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class IndisponibiliteService {

    private final IndisponibiliteDAO dao;

    public IndisponibiliteService(IndisponibiliteDAO dao) {
        this.dao = dao;
    }

    public List<Indisponibilite> lister() { return dao.findAll(); }

    public List<Indisponibilite> parTechnicien(Long technicienId) {
        return dao.findByTechnicienId(technicienId);
    }

    public Indisponibilite ajouter(Indisponibilite i) {
        if (i.getDateFin().isBefore(i.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin doit être après la date de début");
        }
        return dao.save(i);
    }

    public void supprimer(Long id) { dao.deleteById(id); }

    public boolean estDisponible(Long technicienId, LocalDate date) {
        return dao.findByTechnicienIdAndDateDebutLessThanEqualAndDateFinGreaterThanEqual(
                technicienId, date, date).isEmpty();
    }
}
