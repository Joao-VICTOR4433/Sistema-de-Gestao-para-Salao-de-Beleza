package com.salao.factory;

import com.salao.observer.NotificadorClienteEmail;
import com.salao.observer.NotificadorClienteSms;
import com.salao.observer.Observador;

/**
 * PADRÃO DE PROJETO: FACTORY METHOD
 * ------------------------------------
 * Encapsula a decisão de qual implementação concreta de Observador
 * (notificador) deve ser criada, de acordo com o tipo desejado. O restante
 * do sistema (AgendamentoService, SalaoFacade) depende apenas da interface
 * Observador e do método de fábrica, nunca das classes concretas.
 */
public class NotificadorFactory {

    private NotificadorFactory() {
    }

    public static Observador criarNotificador(TipoNotificacao tipo) {
        switch (tipo) {
            case EMAIL:
                return new NotificadorClienteEmail();
            case SMS:
                return new NotificadorClienteSms();
            default:
                throw new IllegalArgumentException("Tipo de notificação desconhecido: " + tipo);
        }
    }
}
