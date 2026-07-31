package com.salao.service;

import com.salao.model.Agendamento;
import com.salao.model.Pagamento;
import com.salao.repository.PagamentoRepository;
import com.salao.strategy.FormaPagamentoStrategy;

import java.util.List;

public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    public Pagamento registrarPagamento(Agendamento agendamento, FormaPagamentoStrategy formaPagamento) {
        double valorOriginal = agendamento.getServico().getPreco();
        Pagamento pagamento = new Pagamento(agendamento, valorOriginal, formaPagamento);
        return pagamentoRepository.salvar(pagamento);
    }

    public List<Pagamento> listarTodos() {
        return pagamentoRepository.listarTodos();
    }
}
