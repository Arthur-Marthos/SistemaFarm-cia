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

import com.Farmacia.entities.Medicamento;
import com.Farmacia.service.MedicamentoService;


@RestController
@RequestMapping ("/medicamentos")
public class MedicamentoController {

	private final com.Farmacia.service.MedicamentoService medicamentoService;
	
	public MedicamentoController(MedicamentoService medicamentoService) {
		this.medicamentoService = medicamentoService;
	}
	
	@GetMapping
	public ResponseEntity <List<Medicamento>> buscarTodosMedicamentos() {
		List<Medicamento> medicamentos = medicamentoService.listarTodas();
		return ResponseEntity.ok(medicamentos);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Medicamento> buscarMedicamentoPorId(@PathVariable Long id) {
		Medicamento medicamento = medicamentoService.buscarPorId(id);
		if (medicamento != null) {
			return ResponseEntity.ok(medicamento);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	@PostMapping
	public ResponseEntity<Medicamento> criarMedicamento (@RequestBody Medicamento medicamento) {
		Medicamento criarMedicamento = medicamentoService.salvar(medicamento);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarMedicamento);
	}
	@PutMapping ("/{id}")
	public ResponseEntity<Medicamento> alterarMedicamento (@PathVariable Long id, @RequestBody Medicamento medicamento) {
		Medicamento alterarMedicamento = medicamentoService.atualizar(id, medicamento);
		if (alterarMedicamento != null) {
			return ResponseEntity.ok(alterarMedicamento);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	@DeleteMapping
	public ResponseEntity<String> deletarMedicamento (@PathVariable Long id) {
		boolean deleted = medicamentoService.deletarMedicamento(id);
		if (deleted) {
			return ResponseEntity.ok("Medicamento deletado com sucesso");
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
}