package com.maintenance.dao;

import com.maintenance.model.Intervention;
import com.maintenance.model.Intervention.StatutIntervention;
import com.maintenance.model.Utilisateur;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface InterventionDAO extends JpaRepository<Intervention, Long> {

    List<Intervention> findByTechnicien(Utilisateur technicien);

    List<Intervention> findByDatePlanifiee(LocalDate jour);

    /** Hours already used by a technician on a day (capacity check: max 8 h). */
    default int chargeDuJour(Utilisateur tech, LocalDate jour) {
        return chargeDuJourHorsStatut(tech, jour, StatutIntervention.ANNULEE).intValue();
    }

    /** Cancelled interventions do not count in the daily load. */
    @Query("""
           SELECT COALESCE(SUM(i.demande.dureeEstimee), 0) FROM Intervention i
           WHERE i.technicien = :tech AND i.datePlanifiee = :jour
           AND i.statut <> :exclu
           """)
    Number chargeDuJourHorsStatut(@Param("tech") Utilisateur tech, @Param("jour") LocalDate jour,
                                @Param("exclu") StatutIntervention exclu);
}
