package com.lunalunera.investigacion.repository;

import com.lunalunera.investigacion.model.Evidence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvidenceRepository extends JpaRepository<Evidence, Long> {
    List<Evidence> findByCasoId(Long caseId);
}