package br.icev.vendas;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        try {

            Produto p1 = new Produto("001", "Camiseta", new BigDecimal("49.90"));
            Produto p2 = new Produto("002", "Calça", new BigDecimal("129.90"));
            Produto p3 = new Produto("003", "Boné", new BigDecimal("39.90"));

            Estoque estoque = new Estoque();
            estoque.adicionar(p1, 10);
            estoque.adicionar(p2, 5);
            estoque.adicionar(p3, 20);

            Map<String, Produto> produtos = new HashMap<>();
            produtos.put(p1.getCodigo(), p1);
            produtos.put(p2.getCodigo(), p2);
            produtos.put(p3.getCodigo(), p3);

            Carrinho carrinho = new Carrinho();

            carrinho.adicionar(p1, 2);
            carrinho.adicionar(p3, 1);

            BigDecimal total = carrinho.getTotal(produtos);

            System.out.println("Total da compra: " + UtilDinheiro.formatar(total));

            System.out.println("\n=== DETALHES DO ESTOQUE ===");
            System.out.println("Camiseta: " + estoque.getQuantidade(p1));
            System.out.println("Calça: " + estoque.getQuantidade(p2));
            System.out.println("Boné: " + estoque.getQuantidade(p3));

            System.out.println("\n=== ITENS NO CARRINHO ===");
            System.out.println("Camiseta: " + carrinho.getQuantidade(p1));
            System.out.println("Boné: " + carrinho.getQuantidade(p3));


            //bloco que captura e trata a exceção
        } catch (QuantidadeInvalidaException | SemEstoqueException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}