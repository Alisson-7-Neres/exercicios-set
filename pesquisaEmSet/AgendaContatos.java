package com.dio.set.pesquisaEmSet;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AgendaContatos {

	Set<Contato> contatos = new HashSet<>();

	public void adicionarContato(String nome, int numero) {
		contatos.add(new Contato(nome, numero));
	}

	public void exibirContatos() {
		System.out.println(contatos.stream().collect(Collectors.toList()));
	}

	public void pesquisarPorNome(String nome) {
		if (!(nome.isEmpty()) && contatos.stream().anyMatch(c -> c.getNome().contains(nome))) {
			System.out.println("Contato encontrado!\n" + contatos.stream().filter(c -> c.getNome().contains(nome)).collect(Collectors.toList()));
		} else {
			System.err.println("Contato inexistente");
		}
	}

	public void atualizarNumeroContato(String nome, int novoNumero) {
		if (contatos.stream().filter(c -> c.getNome().contains(nome)) != null) {
			List<Contato> contato = contatos.stream().filter(c -> c.getNome().contains(nome)).collect(Collectors.toList());
			
			System.out.println("Contato a ser atualizado\n" + contato);
			
			contatos.removeIf(c -> c.getNome() == nome);
			
			adicionarContato(nome, novoNumero);
			
			System.out.println("Contato atualizado!\n" + contatos.stream().filter(c -> c.getNome().contains(nome)).collect(Collectors.toList())); 
		}
	}

}
