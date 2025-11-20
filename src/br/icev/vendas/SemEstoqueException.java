package br.icev.vendas;

public class SemEstoqueException extends RuntimeException {
    public SemEstoqueException(String message) {
        super(message);
    }
}
