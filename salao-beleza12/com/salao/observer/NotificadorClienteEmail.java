package com.salao.observer;

import com.salao.model.Agendamento;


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
