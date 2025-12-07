package com.dio.set.operacoesBasicasComSet;

public class Convidado {
	
	public String nome;
	public int codigoConvite;
	
	public Convidado(String nome, int codigoConvite) {
		this.nome = nome;
		this.codigoConvite = codigoConvite;
	}
	
	public Convidado() {}
	
	public String getNome() {
		return nome;
	}
	
	public int getCodigoConvite() {
		return codigoConvite;
	}
	
	@Override
	public String toString() {
		return "Nome: " + nome + ", Codigo do convite: " + codigoConvite;
	}

}
