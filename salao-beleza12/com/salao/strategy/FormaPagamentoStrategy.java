package com.salao.strategy;

public interface FormaPagamentoStrategy {
    double calcularValorFinal(double valorOriginal);
    String getDescricao();
}
