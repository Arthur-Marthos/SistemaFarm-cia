package com.Farmacia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Farmacia.entities.Farmaceutico;
import com.Farmacia.repository.FarmaceuticoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class FarmaceuticoService {

    @Autowired
    private FarmaceuticoRepository FarmaceuticoRepository;

    public List<Farmaceutico> listarTodas() {
        return FarmaceuticoRepository.findAll();
    }

    public Farmaceutico buscarPorId(Long id) {
        return FarmaceuticoRepository.findById(id).orElse(null);
    }

    public Farmaceutico salvar(Farmaceutico Farmaceutico) {
        return FarmaceuticoRepository.save(Farmaceutico);
    }

    public Farmaceutico atualizar(Long id, Farmaceutico novaFarmaceutico) {
        if (FarmaceuticoRepository.existsById(id)) {
            novaFarmaceutico.setId(id);
            return FarmaceuticoRepository.save(novaFarmaceutico);
        }
        else {
        return null;
        }
    }

    public boolean deletarFarmaceutico(Long id) {
		Optional<Farmaceutico> existeFarmaceutico = FarmaceuticoRepository.findById(id);
		if (existeFarmaceutico.isPresent()) {
			FarmaceuticoRepository.deleteById(id);
			return true;
		}else {
			return false;
		}
	}
}