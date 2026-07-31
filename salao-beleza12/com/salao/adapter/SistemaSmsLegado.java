package com.salao.adapter;

/**
 * Simula uma API de SMS de um fornecedor externo/legado, já existente na
 * empresa, com uma assinatura de método incompatível com a interface
 * Observador usada pelo restante do sistema.
 */
public class SistemaSmsLegado {
    public void enviarMensagemTexto(String numeroDestino, String mensagem) {
        System.out.println("[SMS-LEGADO / API externa] Para " + numeroDestino + ": " + mensagem);
    }
}
