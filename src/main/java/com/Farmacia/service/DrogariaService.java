package com.Farmacia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Farmacia.entities.Drogaria;
import com.Farmacia.repository.DrogariaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DrogariaService {

    @Autowired
    private DrogariaRepository drogariaRepository;

    public List<Drogaria> listarTodas() {
        return drogariaRepository.findAll();
    }

    public Drogaria buscarPorId(Long id) {
        return drogariaRepository.findById(id).orElse(null);
    }

    public Drogaria salvar(Drogaria drogaria) {
        return drogariaRepository.save(drogaria);
    }

    public Drogaria atualizar(Long id, Drogaria novaDrogaria) {
        if (drogariaRepository.existsById(id)) {
            novaDrogaria.setId(id);
            return drogariaRepository.save(novaDrogaria);
        }
        else {
        return null;
        }
    }

    public boolean deletarDrogaria(Long id) {
		Optional<Drogaria> existeDrogaria = drogariaRepository.findById(id);
		if (existeDrogaria.isPresent()) {
			drogariaRepository.deleteById(id);
			return true;
		}else {
			return false;
		}
	}
}