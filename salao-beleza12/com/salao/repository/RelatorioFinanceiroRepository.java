package com.salao.repository;

public interface RelatorioFinanceiroRepository {
    void salvar(double total);
    Double buscarUltimoValor();
}
