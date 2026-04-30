package com.Farmacia.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Farmacêutico")
public class Farmaceutico {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull(message = "O campo nome não pode estar vazio")
	private String nome;

	@NotNull(message = "O campo endereço não pode estar vazio")
	private String endereco;

	@Size(max = 11)
	private String telefone;

	@NotNull(message = "Não deixe o campo vazio!")
	@NotBlank(message = "Não deixe o campo em branco!")
	@Size(max = 11)
	private String cpf;

	@NotNull(message = "Não deixe o campo vazio!")
	@NotBlank(message = "Não deixe o campo em branco!")
	@Size(max = 9)
	private String rg;

	@NotNull(message = "O farmacêutico deve possuir um salário!")
	@Min(value = 1621, message = "O salário deve ter pelo menos um salário mínimo")
	private double salario;

	@NotNull(message = "O campo CRF não pode estar vazio!")
	@NotBlank(message = "O campo não pode estar em branco")
	@Size(min = 1, max = 5)
	private String crf;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getRg() {
		return rg;
	}

	public void setRg(String rg) {
		this.rg = rg;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public String getCrf() {
		return crf;
	}

	public void setCrf(String crf) {
		this.crf = crf;
	}

}