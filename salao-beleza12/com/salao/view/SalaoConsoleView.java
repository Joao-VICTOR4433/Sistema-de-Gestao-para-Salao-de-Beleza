package com.salao.view;

import com.salao.model.*;
import com.salao.nullobject.IProfissional;

import java.util.List;
import java.util.Map;

/**
 * Camada de apresentação (View): concentra toda a formatação/impressão em
 * console, para que Main/Controller não precisem conhecer detalhes de
 * exibição.
 */
public class SalaoConsoleView {

    public void exibirTitulo(String titulo) {
        System.out.println("=====================================================");
        System.out.println(" " + titulo);
        System.out.println("=====================================================\n");
    }

    public void exibirSecao(String texto) {
        System.out.println("\n>> " + texto + "\n");
    }

    public void exibir(Object objeto) {
        System.out.println(objeto);
    }

    public void exibirErro(String contexto, String mensagem) {
        System.out.println(contexto + ": " + mensagem);
    }

    public void exibirProfissionalNaoEncontrado(IProfissional profissional) {
        System.out.println("Busca de profissional inexistente -> " + profissional.getNome()
                + " (isNulo=" + profissional.isNulo() + ")");
    }

    public void exibirHistorico(List<Agendamento> historico) {
        for (Agendamento a : historico) {
            System.out.println(" - " + a);
        }
    }

    public void exibirFaturamento(double total) {
        System.out.printf("Faturamento total: R$%.2f%n", total);
    }

    public void exibirPorStatus(Map<StatusAgendamento, Long> porStatus) {
        for (Map.Entry<StatusAgendamento, Long> entrada : porStatus.entrySet()) {
            System.out.println(" - " + entrada.getKey() + ": " + entrada.getValue());
        }
    }
}
