package com.dio.set.pesquisaEmSet;

import java.util.HashSet;
import java.util.Set;

public class ListaTarefas {

	Set<Tarefa> tarefas = new HashSet<>();

	public void adicionarTarefa(String descricao) {
		if (tarefas.stream().noneMatch(t -> t.getDescricao().contains(descricao))) {
			tarefas.add(new Tarefa(descricao));
		} else {
			System.err.println("Taefa já existi! " + descricao);
		}
	}

	public void removerTarefa(String descricao) {
		if (!descricao.isEmpty() && tarefas.stream().anyMatch(t -> t.getDescricao().contains(descricao))) {
			tarefas.removeIf(t -> t.getDescricao().contains(descricao));
			System.out.println(
					"############################\nTarefa removida: " + descricao + "\n############################");
		} else {
			System.err.println("Tarefa inexistente! " + descricao);
		}
	}

	public void exibirTarefas() {
		for (Tarefa tarefa : tarefas) {
			System.out.println(tarefa.toString());
		}
	}

	public void contarTarefas() {
		System.out.println("Número(s) de tarefa(s): " + tarefas.size());
	}

	public void obterTarefasConcluidas() {
		System.out.println("############################\nTarefa(s) concluída(s): ");
		tarefas.stream().filter(t -> t.getTarefaConcluida() == true).forEach(t -> {
				System.out.println(t.toString());
		});
		System.out.println("############################");
	}

	public void obterTarefasPendentes() {
		System.out.println("############################\nTarefa(s) pendente(s)");
		tarefas.stream().filter(t -> t.getTarefaConcluida() == false).forEach(t -> {
				System.out.println(t.toString());
		});
		System.out.println("############################");
	}

	public void marcarTarefaConcluida(String descricao) {
		tarefas.removeIf(t -> t.getDescricao().contains(descricao));
		tarefas.add(new Tarefa(descricao, true));
	}

	public void marcarTarefaPendente(String descricao) {
		tarefas.stream().filter(t -> t.getTarefaConcluida() != true).forEach(t -> {
			if (t.getTarefaConcluida() == false) {
			}
		});
	}

	public void limparListaTarefas() {
		tarefas.clear();
		System.out.println(tarefas.toString());
	}
}
