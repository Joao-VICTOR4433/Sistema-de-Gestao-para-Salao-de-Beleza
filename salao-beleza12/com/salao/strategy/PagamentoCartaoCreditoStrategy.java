package com.salao.strategy;

public class PagamentoCartaoCreditoStrategy implements FormaPagamentoStrategy {
    private static final double TAXA_JUROS_MENSAL = 0.02;
    private final int parcelas;

    public PagamentoCartaoCreditoStrategy(int parcelas) {
        if (parcelas < 1) {
            throw new IllegalArgumentException("O número de parcelas deve ser maior ou igual a 1.");
        }
        this.parcelas = parcelas;
    }

    @Override
    public double calcularValorFinal(double valorOriginal) {
        if (parcelas == 1) {
            return arredondar(valorOriginal);
        }
        double valorComJuros = valorOriginal * Math.pow(1 + TAXA_JUROS_MENSAL, parcelas - 1);
        return arredondar(valorComJuros);
    }

    public int getParcelas() { return parcelas; }

    @Override
    public String getDescricao() {
        if (parcelas == 1) {
            return "Cartão de Crédito à vista";
        }
        return String.format("Cartão de Crédito em %dx (2%% a.m.)", parcelas);
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
