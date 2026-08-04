package com.salao.factory;

import com.salao.observer.NotificadorClienteEmail;
import com.salao.observer.NotificadorClienteSms;
import com.salao.observer.Observador;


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
