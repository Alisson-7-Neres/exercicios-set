package com.dio.set.ordenacaoEmSet;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class CadastroProdutos {
	
	Set<Produto> produtos = new HashSet<>();
	
	public void adicionarProduto(long cod, String nome, double preco, int quantidade) {
		produtos.add(new Produto(cod,nome,preco,quantidade));
	}
	public void exibirProdutoPorNome() {
        Comparator<Produto> nomeComparator = Comparator.comparing(Produto::getNome);
        Set<Produto> sortedProdutos = new TreeSet<>(nomeComparator);
        sortedProdutos.addAll(produtos);

        System.out.println("Produtos por ordem alfabética");
		for (Produto produto : sortedProdutos) {
			System.out.println(produto.toString());
		}
	}
	public void exibirProdutosPorPreco() {
		Comparator<Produto> precoComparator = Comparator.comparing(Produto::getPreco);
		Set<Produto> sortedPreco = new TreeSet<>(precoComparator);
		sortedPreco.addAll(produtos);
		
		System.out.println("Exibindo produtos por preço crescente");
		for (Produto produto : sortedPreco) {
			System.out.println(produto.toString());
		}
	}

}
