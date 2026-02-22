package com.lunalunera.investigacion.repository;

import com.lunalunera.investigacion.model.Victim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VictimRepository extends JpaRepository<Victim, Long> {
    List<Victim> findByCasoId(Long caseId);
}