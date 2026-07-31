package com.salao.strategy;

public class PagamentoDinheiroStrategy implements FormaPagamentoStrategy {
    private static final double PERCENTUAL_DESCONTO = 0.05;

    @Override
    public double calcularValorFinal(double valorOriginal) {
        return arredondar(valorOriginal * (1 - PERCENTUAL_DESCONTO));
    }

    @Override
    public String getDescricao() {
        return "Dinheiro (5% de desconto)";
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
