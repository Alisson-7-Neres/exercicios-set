package com.dio.set.pesquisaEmSet;

public class Contato {
	
	private String nome;
	private int numero;
	
	public Contato (String nome, int numero) {
		this.nome = nome;
		this.numero = numero;
	}
	
	public Contato () {}
	
	public String getNome() {
		return nome;
	}
	
	public int getNumero() {
		return numero;
	}
	
	@Override
	public String toString() {
		return "Nome: " + nome + "\nNúmero: " + numero + "\n";
	}
	
}
