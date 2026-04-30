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
import com.Farmacia.entities.Drogaria;
import com.Farmacia.service.DrogariaService;


@RestController
@RequestMapping("/drogarias")

public class DrogariaController {

	private final DrogariaService drogariaService;

	public DrogariaController(DrogariaService drogariaService) {
		this.drogariaService = drogariaService;
	}

	@GetMapping
	public ResponseEntity<List<Drogaria>> buscarTodasDrogarias() {
		List<Drogaria> drogarias = drogariaService.listarTodas();
		return ResponseEntity.ok(drogarias);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Drogaria> buscarDrogariaPorId(@PathVariable Long id) {
		Drogaria drogaria = drogariaService.buscarPorId(id);
		if (drogaria != null) {
			return ResponseEntity.ok(drogaria);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@PostMapping
	public ResponseEntity<Drogaria> criarDrogaria(@RequestBody Drogaria drogaria) {
		Drogaria criarDrogaria = drogariaService.salvar(drogaria);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarDrogaria);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Drogaria> alterarDrogaria(@PathVariable Long id, @RequestBody Drogaria drogaria) {
		Drogaria alterarDrogaria = drogariaService.atualizar(id, drogaria);
		if (drogaria != null) {
			return ResponseEntity.ok(alterarDrogaria);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletarDrogaria(@PathVariable Long id) {
		boolean deleted = drogariaService.deletarDrogaria(id);
		if (deleted) {
			return ResponseEntity.ok("Drogaria deletada com sucesso");
		} else {
			return ResponseEntity.notFound().build();
		}

	}
}