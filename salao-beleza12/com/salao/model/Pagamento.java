package com.salao.model;

import com.salao.strategy.FormaPagamentoStrategy;

import java.time.LocalDateTime;


public class Pagamento {

    private static int contadorId = 1;

    private final int id;
    private final Agendamento agendamento;
    private final double valorOriginal;
    private final FormaPagamentoStrategy formaPagamento;
    private final double valorFinal;
    private final LocalDateTime dataPagamento;

    public Pagamento(Agendamento agendamento, double valorOriginal, FormaPagamentoStrategy formaPagamento) {
        this.id = contadorId++;
        this.agendamento = agendamento;
        this.valorOriginal = valorOriginal;
        this.formaPagamento = formaPagamento;
        this.valorFinal = formaPagamento.calcularValorFinal(valorOriginal);
        this.dataPagamento = LocalDateTime.now();
    }

    public Pagamento(int id, Agendamento agendamento, double valorOriginal, double valorFinal,
                     FormaPagamentoStrategy formaPagamento, LocalDateTime dataPagamento) {
        this.id = id;
        if (id >= contadorId) {
            contadorId = id + 1;
        }
        this.agendamento = agendamento;
        this.valorOriginal = valorOriginal;
        this.formaPagamento = formaPagamento;
        this.valorFinal = valorFinal;
        this.dataPagamento = dataPagamento;
    }

    public int getId() { return id; }
    public Agendamento getAgendamento() { return agendamento; }
    public double getValorOriginal() { return valorOriginal; }
    public FormaPagamentoStrategy getFormaPagamento() { return formaPagamento; }
    public double getValorFinal() { return valorFinal; }
    public LocalDateTime getDataPagamento() { return dataPagamento; }

    @Override
    public String toString() {
        return String.format("Pagamento{id=%d, cliente='%s', forma='%s', valorOriginal=R$%.2f, valorFinal=R$%.2f}",
                id, agendamento.getCliente().getNome(), formaPagamento.getDescricao(),
                valorOriginal, valorFinal);
    }
}
