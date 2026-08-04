package com.salao.observer;

import com.salao.model.Agendamento;

import java.util.ArrayList;
import java.util.List;


public class AgendamentoObservavel {

    private final List<Observador> observadores = new ArrayList<>();

    public void adicionarObservador(Observador observador) {
        observadores.add(observador);
    }

    public void removerObservador(Observador observador) {
        observadores.remove(observador);
    }

    public void notificarObservadores(Agendamento agendamento) {
        for (Observador observador : observadores) {
            observador.notificar(agendamento);
        }
    }
}
