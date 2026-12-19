package com.equipement.service;

import com.equipement.entity.Equipement;
import com.equipement.repository.EquipementRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipementService {

    private final EquipementRepository equipementRepository;

    public EquipementService(EquipementRepository equipementRepository) {
        this.equipementRepository = equipementRepository;
    }

    // Récupérer tous les équipements
    public List<Equipement> getAllEquipements() {
        return equipementRepository.findAll();
    }

    // Récupérer un équipement par ID
    public Optional<Equipement> getEquipementById(Long id) {
        return equipementRepository.findById(id);
    }

    // Ajouter un équipement
    public Equipement addEquipement(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    // Modifier un équipement
    public Equipement updateEquipement(Long id, Equipement equipement) {

        Optional<Equipement> existingEquipement =
                equipementRepository.findById(id);

        if (existingEquipement.isPresent()) {

            Equipement e = existingEquipement.get();

            e.setDesignation(equipement.getDesignation());
            e.setLieu(equipement.getLieu());

            return equipementRepository.save(e);
        }

        return null;
    }

    // Supprimer un équipement
    public boolean deleteEquipement(Long id) {

        if (equipementRepository.existsById(id)) {

            equipementRepository.deleteById(id);

            return true;
        }

        return false;
    }
}
