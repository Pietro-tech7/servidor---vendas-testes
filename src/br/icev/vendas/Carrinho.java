package br.icev.vendas;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Carrinho {

    private Map<String, Integer> itens = new HashMap<>();

    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade inválida!");
        }

        itens.put(produto.getCodigo(), itens.getOrDefault(produto.getCodigo(), 0) + quantidade);
    }

    public int getQuantidade(Produto produto) {
        return itens.getOrDefault(produto.getCodigo(), 0);
    }

    public BigDecimal getTotal(Map<String, Produto> produtos) {
        BigDecimal total = BigDecimal.ZERO;

        for (String codigo : itens.keySet()) {
            Produto p = produtos.get(codigo);
            int qnt = itens.get(codigo);

            total = total.add(p.getPreco().multiply(BigDecimal.valueOf(qnt)));
        }

        return total;
    }
}
