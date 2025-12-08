package com.dio.set.operacoesBasicasComSet;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class ConjuntoPalavrasUnicas {

	Set<String> palavras = new HashSet<>();

	public void adicionarPalavra(String palavra) {
		palavras.add(palavra);
	}

	public void removerPalavra(String palavra) {
		if (palavras.stream().filter(p -> p.equalsIgnoreCase(palavra)).findFirst().isPresent()) {
			palavras.removeIf(p -> p.contains(palavra));
			System.out.printf("%s: Foi removido!%n", palavra);
			exibirPalavrasUnicas();
		} else {
			System.err.println("Inexistente");
		}
	}

	public void verificarPalavra(String palavra) {
		if (palavra != null && palavras.stream().anyMatch(p -> p.contains(palavra)) && !(palavra.isEmpty())) {
			System.out.println(
					"Encontrado: " + palavras.stream().filter(p -> p.contains(palavra)).collect(Collectors.toList()));
		} else {
			System.err.printf("'%s': Palavra não encontrada!%n", palavra);
		}
	}

	public String exibirPalavrasUnicas() {
		return palavras.toString();
	}
}
