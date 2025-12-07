package com.dio.set.operacoesBasicasComSet;

import java.util.HashSet;
import java.util.Set;

public class ConjuntoConvidados {
	
	Set<Convidado> convidados = new HashSet<Convidado>();
	
	public Set<Convidado> adicionarConvidado(String nome, int codigoConvite) {
		convidados.add(new Convidado(nome, codigoConvite));
		return convidados;
	}
	
	public void removerConvidadoPorCodigoConvite(int codigoConvite) {
		if (convidados.stream().filter(c -> c.getCodigoConvite() == codigoConvite).findFirst().isPresent()) {
			convidados.removeIf(c -> c.getCodigoConvite() == codigoConvite);
			System.out.println("Removido!");
		} else {
			System.err.println("Código inválido!");
		}
		
	}
	
	public Set<Convidado> contarConvidados() {
		System.out.println("Número de convidados: " + convidados.stream().mapToInt(c -> c.codigoConvite).count());
		return convidados;
	}
	
	public Set<Convidado> exibirConvidados() {
		for (Convidado convidado : convidados) {
			System.out.println(convidado.toString());
		}
		return convidados;
	}
}