package com.salao.observer;

import com.salao.model.Agendamento;


public interface Observador {
    void notificar(Agendamento agendamento);
}
