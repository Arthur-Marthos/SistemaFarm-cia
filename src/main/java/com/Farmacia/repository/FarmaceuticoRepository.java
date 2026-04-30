package com.Farmacia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Farmacia.entities.Farmaceutico;

public interface FarmaceuticoRepository extends JpaRepository<Farmaceutico, Long> {
}