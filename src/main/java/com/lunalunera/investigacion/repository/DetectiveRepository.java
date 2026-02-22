package com.lunalunera.investigacion.repository;

import com.lunalunera.investigacion.model.Detective;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetectiveRepository extends JpaRepository<Detective, Long> {}