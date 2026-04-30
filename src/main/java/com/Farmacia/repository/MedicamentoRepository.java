package com.Farmacia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Farmacia.entities.Medicamento;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {
}