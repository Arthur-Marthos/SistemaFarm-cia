package com.Farmacia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Farmacia.entities.Medicamento;
import com.Farmacia.repository.MedicamentoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MedicamentoService {

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    public List<Medicamento> listarTodas() {
        return medicamentoRepository.findAll();
    }

    public Medicamento buscarPorId(Long id) {
        return medicamentoRepository.findById(id).orElse(null);
    }

    public Medicamento salvar(Medicamento medicamento) {
        return medicamentoRepository.save(medicamento);
    }

    public Medicamento atualizar(Long id, Medicamento novamedicamento) {
        if (medicamentoRepository.existsById(id)) {
            novamedicamento.setId(id);
            return medicamentoRepository.save(novamedicamento);
        }
        else {
        return null;
        }
    }

    public boolean deletarMedicamento(Long id) {
		Optional<Medicamento> existemedicamento = medicamentoRepository.findById(id);
		if (existemedicamento.isPresent()) {
			medicamentoRepository.deleteById(id);
			return true;
		}else {
			return false;
		}
	}
}