package com.lunalunera.investigacion.repository;

import com.lunalunera.investigacion.model.Suspect;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SuspectRepository extends JpaRepository<Suspect, Long> {}