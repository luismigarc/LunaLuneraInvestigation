package com.lunalunera.investigacion.repository;

import com.lunalunera.investigacion.model.CaseFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CaseFileRepository extends JpaRepository<CaseFile, Long> {}