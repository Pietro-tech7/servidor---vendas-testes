package br.icev.vendas;

public class QuantidadeInvalidaException extends RuntimeException {
    public QuantidadeInvalidaException(String message) {
        super(message);
    }
}
