package com.salao.observer;

import com.salao.model.Agendamento;

/**
 * Observador concreto: simula o envio de um SMS de confirmação/atualização
 * ao cliente sempre que o status do agendamento muda.
 */
public class NotificadorClienteSms implements Observador {
    @Override
    public void notificar(Agendamento agendamento) {
        System.out.printf("[SMS para %s] Agendamento '%s' em %s: status %s.%n",
                agendamento.getCliente().getTelefone(),
                agendamento.getServico().getNome(),
                agendamento.getDataHora(),
                agendamento.getStatus());
    }
}
