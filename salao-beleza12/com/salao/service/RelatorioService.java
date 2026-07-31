package com.salao.service;

import com.salao.model.Pagamento;

public class RelatorioService {

    private final PagamentoService pagamentoService;

    public RelatorioService(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    public double faturamentoTotal() {
        double total = 0.0;
        for (Pagamento p : pagamentoService.listarTodos()) {
            total += p.getValorFinal();
        }
        return total;
    }
}
