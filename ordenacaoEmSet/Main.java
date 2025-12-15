package com.dio.set.ordenacaoEmSet;

public class Main {
	public static void main(String[] args) {
		
		CadastroProdutos cadastroProdutos = new CadastroProdutos();
		
		cadastroProdutos.adicionarProduto(779788, "Nintendo Switch 2", 3905.07, 1);
		cadastroProdutos.adicionarProduto(989702, "PlayStation 5", 2789.07, 1);
		cadastroProdutos.adicionarProduto(463542, "Placa de vídeo RX 7600 Series", 1449.99, 1);
		cadastroProdutos.adicionarProduto(320799, "Processador AMD Ryzen 5 5500", 599.99, 1);
		cadastroProdutos.adicionarProduto(802431, "Smart Tv hq 60 4k", 1989.00, 1);
		
		cadastroProdutos.exibirProdutoPorNome();
		cadastroProdutos.exibirProdutosPorPreco();
	}

}
