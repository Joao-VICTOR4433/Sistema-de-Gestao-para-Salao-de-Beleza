package com.salao.observer;

import com.salao.model.Agendamento;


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
