package com.Farmacia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Farmacia.entities.Drogaria;

public interface DrogariaRepository extends JpaRepository<Drogaria, Long> {
}