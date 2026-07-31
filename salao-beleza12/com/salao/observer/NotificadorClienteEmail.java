package com.salao.observer;

import com.salao.model.Agendamento;

/**
 * Observador concreto: simula o envio de um e-mail de confirmação/atualização
 * ao cliente sempre que o status do agendamento muda.
 */
public class NotificadorClienteEmail implements Observador {
    @Override
    public void notificar(Agendamento agendamento) {
        System.out.printf("[E-MAIL para %s] Seu agendamento de '%s' em %s agora está %s.%n",
                agendamento.getCliente().getEmail(),
                agendamento.getServico().getNome(),
                agendamento.getDataHora(),
                agendamento.getStatus());
    }
}
