package com.maintenance.dao;

import com.maintenance.model.Competence;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CompetenceDAO extends JpaRepository<Competence, Long> {
    List<Competence> findByTechnicienId(Long technicienId);
}
