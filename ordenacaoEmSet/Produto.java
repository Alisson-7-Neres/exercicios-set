package com.dio.set.ordenacaoEmSet;

public class Produto {
	
	private String nome;
	private long cod;
	private double preco;
	private int quantidade;
	
	public Produto(long cod, String nome, double preco, int quantidade) {
		this.cod = cod;
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade;
	}
	public Produto() {}
	
	public String getNome() {
		return nome;
	}
	public long getCod() {
		return cod;
	}
	public double getPreco() {
		return preco;
	}
	public int getQuantidade() {
		return quantidade;
	}
	
	@Override
	public String toString() {
		return "Nome: " + nome + ",Código: " + cod + ",Preço: R$" + preco + ",Quantidade: " + quantidade;
	}
}
