package com.Farmacia.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Farmacia.entities.Farmaceutico;
import com.Farmacia.service.FarmaceuticoService;


@RestController
@RequestMapping("/farmaceuticos")
public class FarmaceuticoController {

	private final FarmaceuticoService farmaceuticoService;

	public FarmaceuticoController(FarmaceuticoService farmaceuticoService) {
		this.farmaceuticoService = farmaceuticoService;
	}

	@GetMapping
	public ResponseEntity<List<Farmaceutico>> buscarTodosFarmaceuticos() {
		List<Farmaceutico> farmaceuticos = farmaceuticoService.listarTodas();
		return ResponseEntity.ok(farmaceuticos);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Farmaceutico> buscarFarmaceuticoPorId(@PathVariable Long id) {
		Farmaceutico farmaceutico = farmaceuticoService.buscarPorId(id);
		if (farmaceutico != null) {
			return ResponseEntity.ok(farmaceutico);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@PostMapping
	public ResponseEntity<Farmaceutico> criarFarmaceutico(@RequestBody Farmaceutico farmaceutico) {
		Farmaceutico criarFarmaceutico = farmaceuticoService.salvar(farmaceutico);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarFarmaceutico);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Farmaceutico> alterarFarmaceutico(@PathVariable Long id,
			@RequestBody Farmaceutico farmaceutico) {
		Farmaceutico alterarFarmaceutico = farmaceuticoService.atualizar(id, farmaceutico);
		if (alterarFarmaceutico != null) {
			return ResponseEntity.ok(alterarFarmaceutico);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping
	public ResponseEntity<String> deletarFarmaceutico(@PathVariable Long id) {
		boolean deleted = farmaceuticoService.deletarFarmaceutico(id);
		if (deleted) {
			return ResponseEntity.ok("Usuário deletado com sucesso");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}