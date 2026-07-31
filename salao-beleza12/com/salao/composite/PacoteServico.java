package com.salao.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * PADRÃO DE PROJETO: COMPOSITE (nó composto)
 * -------------------------------------------
 * Agrupa vários ComponenteServico (serviços simples ou até outros
 * pacotes) e expõe preço/duração como a soma dos itens que o compõem.
 */
public class PacoteServico implements ComponenteServico {

    private final String nome;
    private final List<ComponenteServico> itens = new ArrayList<>();

    public PacoteServico(String nome) {
        this.nome = nome;
    }

    public void adicionar(ComponenteServico componente) {
        itens.add(componente);
    }

    public void remover(ComponenteServico componente) {
        itens.remove(componente);
    }

    public List<ComponenteServico> getItens() {
        return Collections.unmodifiableList(itens);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {
        double total = 0.0;
        for (ComponenteServico item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    @Override
    public int getDuracaoMinutos() {
        int total = 0;
        for (ComponenteServico item : itens) {
            total += item.getDuracaoMinutos();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("PacoteServico{nome='%s', itens=%d, preco=R$%.2f, duracao=%dmin}",
                nome, itens.size(), getPreco(), getDuracaoMinutos());
    }
}
