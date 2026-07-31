package com.salao.strategy;

public class PagamentoCartaoDebitoStrategy implements FormaPagamentoStrategy {
    @Override
    public double calcularValorFinal(double valorOriginal) {
        return valorOriginal;
    }

    @Override
    public String getDescricao() {
        return "Cartão de Débito";
    }
}
