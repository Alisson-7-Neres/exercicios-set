package com.dio.set.operacoesBasicasComSet;

public class Main {
	
	public static void main(String[] args) {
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
	}

}
