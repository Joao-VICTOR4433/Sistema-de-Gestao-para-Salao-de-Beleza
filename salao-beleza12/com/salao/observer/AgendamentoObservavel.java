package com.salao.observer;

import com.salao.model.Agendamento;

import java.util.ArrayList;
import java.util.List;

/**
 * PADRÃO DE PROJETO: OBSERVER (sujeito/observável)
 * --------------------------------------------------
 * Mantém a lista de observadores interessados em eventos de agendamento
 * (criação, conclusão, cancelamento) e os notifica sempre que o
 * AgendamentoService dispara um evento, sem que o serviço precise saber
 * quem são os interessados nem como cada um reage.
 */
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
