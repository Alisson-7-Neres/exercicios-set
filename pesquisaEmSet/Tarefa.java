package com.dio.set.pesquisaEmSet;

public class Tarefa {
	
	private String descricao;
	private boolean tarefaConcluida;
	
	public Tarefa(String descricao) {
		this.descricao = descricao;
	}
	
	public Tarefa(String descricao, boolean tarefaConcluida) {
		this.descricao = descricao;
		this.tarefaConcluida = tarefaConcluida;
	}
	
	public Tarefa() {}
	
	public String getDescricao() {
		return descricao;
	}
	public boolean getTarefaConcluida() {
		return tarefaConcluida;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	@Override
	public String toString() {
		return "Descrição: " + descricao + ", concluída: " + tarefaConcluida;
	}

}
