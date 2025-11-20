package br.icev.vendas;

import java.util.HashMap;
import java.util.Map;

public class Estoque {

    private Map<String, Integer> itens = new HashMap<>();

    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade inválida!");
        }

        itens.put(produto.getCodigo(), itens.getOrDefault(produto.getCodigo(), 0) + quantidade);
    }

    public void remover(Produto produto, int quantidade)
            throws QuantidadeInvalidaException, SemEstoqueException {

        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade inválida!");
        }

        int estoqueAtual = itens.getOrDefault(produto.getCodigo(), 0);

        if (estoqueAtual < quantidade) {
            throw new SemEstoqueException("Estoque insuficiente!");
        }

        itens.put(produto.getCodigo(), estoqueAtual - quantidade);
    }

    public int getQuantidade(Produto produto) {
        return itens.getOrDefault(produto.getCodigo(), 0);
    }
}
