package com.dio.set.pesquisaEmSet;

public class Main {
	
	public static void main (String[] args) {
		
		AgendaContatos agendaContatos = new AgendaContatos();
		
		agendaContatos.adicionarContato("Elisa Torres", 98762146);
		agendaContatos.adicionarContato("Bruno Mendes", 98662446);
		agendaContatos.adicionarContato("Carla Rivas", 95476331);
		agendaContatos.adicionarContato("Ana Silva", 978951493);
		agendaContatos.adicionarContato("Daniel", 999987426);
		
		agendaContatos.exibirContatos();
		agendaContatos.pesquisarPorNome("Elisa");
		agendaContatos.pesquisarPorNome("Fernanda");
		agendaContatos.atualizarNumeroContato("Ana Silva", 996487329);
	}

}
