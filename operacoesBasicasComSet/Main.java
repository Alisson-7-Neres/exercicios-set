package com.dio.set.operacoesBasicasComSet;

public class Main {
	
	public static void main(String[] args) {
		
		/*
		ConjuntoConvidados conjuntoConvidados = new ConjuntoConvidados();
		
		conjuntoConvidados.adicionarConvidado("Ana Silva", 1001);
		conjuntoConvidados.adicionarConvidado("Bruno Mendes", 2055);
		conjuntoConvidados.adicionarConvidado("Carla Rivas", 3120);
		conjuntoConvidados.adicionarConvidado("Daniel", 4007);
		conjuntoConvidados.adicionarConvidado("Elisa Torres", 5599);
		
		conjuntoConvidados.exibirConvidados();
		conjuntoConvidados.contarConvidados();
		conjuntoConvidados.removerConvidadoPorCodigoConvite(2055);
		conjuntoConvidados.contarConvidados();
		*/
		
		ConjuntoPalavrasUnicas conjuntoPalavrasUnicas = new ConjuntoPalavrasUnicas();
		
		conjuntoPalavrasUnicas.adicionarPalavra("Carla Rivas");
		conjuntoPalavrasUnicas.adicionarPalavra("Bruno Mendes");
		conjuntoPalavrasUnicas.adicionarPalavra("Ana Silva");
		conjuntoPalavrasUnicas.adicionarPalavra("Daniel");
		conjuntoPalavrasUnicas.adicionarPalavra("Elisa Torres");
		
		System.out.println(conjuntoPalavrasUnicas.exibirPalavrasUnicas());
		conjuntoPalavrasUnicas.removerPalavra("Daniel");
		conjuntoPalavrasUnicas.removerPalavra("Cafú");
		System.out.println(conjuntoPalavrasUnicas.exibirPalavrasUnicas());
		conjuntoPalavrasUnicas.verificarPalavra("Mendes");
		conjuntoPalavrasUnicas.verificarPalavra("Nendes");
	}

}
