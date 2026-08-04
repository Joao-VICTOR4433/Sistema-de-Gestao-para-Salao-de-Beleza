package com.salao.controller;

import com.salao.facade.SalaoFacade;

public class RelatorioController {
    private final SalaoFacade facade = SalaoFacade.getInstance();

    public double faturamentoTotal() {
        return facade.faturamentoTotal();
    }

    public Double ultimoValorPersistido() {
        return facade.ultimoValorRelatorioFinanceiroPersistido();
    }
}
