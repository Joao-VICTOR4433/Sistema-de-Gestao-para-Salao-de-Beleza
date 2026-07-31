package com.salao.observer;

import com.salao.model.Agendamento;

/**
 * PADRÃO DE PROJETO: OBSERVER
 * ---------------------------
 * Contrato que todo "interessado" em mudanças de status de um agendamento
 * deve implementar (ex.: enviar e-mail, SMS, atualizar um painel etc.).
 */
public interface Observador {
    void notificar(Agendamento agendamento);
}
