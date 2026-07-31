package com.salao.model;

import com.salao.strategy.FormaPagamentoStrategy;

import java.time.LocalDateTime;

/**
 * Representa o pagamento de um agendamento.
 * É o "contexto" do padrão Strategy: delega o cálculo do valor final
 * à estratégia de forma de pagamento que foi escolhida pelo cliente.
 */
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
