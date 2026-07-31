package com.salao.adapter;

import com.salao.model.Agendamento;
import com.salao.observer.Observador;

/**
 * PADRÃO DE PROJETO: ADAPTER
 * ----------------------------
 * Adapta a interface incompatível de SistemaSmsLegado para a interface
 * Observador esperada pelo restante do sistema, permitindo reaproveitar a
 * API externa/legada sem alterar seu código-fonte nem o do sistema.
 */
public class SmsLegadoAdapter implements Observador {

    private final SistemaSmsLegado sistemaLegado;

    public SmsLegadoAdapter(SistemaSmsLegado sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    @Override
    public void notificar(Agendamento agendamento) {
        String mensagem = String.format("Agendamento de '%s' em %s: status %s.",
                agendamento.getServico().getNome(), agendamento.getDataHora(), agendamento.getStatus());
        sistemaLegado.enviarMensagemTexto(agendamento.getCliente().getTelefone(), mensagem);
    }
}
