package com.salao.model;

import com.salao.composite.ComponenteServico;

/**
 * Representa um serviço individual oferecido pelo salão (corte, manicure,
 * coloração etc.). É a "folha" do padrão Composite (ver ComponenteServico).
 */
public class Servico implements ComponenteServico {

    private static int contadorId = 1;

    private final int id;
    private String nome;
    private double preco;
    private int duracaoMinutos;

    public Servico(String nome, double preco, int duracaoMinutos) {
        this.id = contadorId++;
        this.nome = nome;
        this.preco = preco;
        this.duracaoMinutos = duracaoMinutos;
    }

    public int getId() { return id; }

    @Override
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public int getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(int duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }

    @Override
    public String toString() {
        return String.format("Servico{id=%d, nome='%s', preco=R$%.2f, duracao=%dmin}",
                id, nome, preco, duracaoMinutos);
    }
}
