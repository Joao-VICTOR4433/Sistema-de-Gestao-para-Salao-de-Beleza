package com.salao.controller;

import com.salao.facade.SalaoFacade;
import com.salao.model.Agendamento;
import com.salao.model.Pagamento;
import com.salao.strategy.FormaPagamentoStrategy;

public class PagamentoController {
    private final SalaoFacade facade = SalaoFacade.getInstance();

    public Pagamento registrar(Agendamento agendamento, FormaPagamentoStrategy forma) {
        return facade.registrarPagamento(agendamento, forma);
    }
}
