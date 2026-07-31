package com.salao.model;

import com.salao.exception.EstoqueInsuficienteException;

public class Produto {

    private static int contadorId = 1;

    private final int id;
    private String nome;
    private int quantidadeEstoque;
    private double precoUnitario;

    public Produto(String nome, int quantidadeEstoque, double precoUnitario) {
        this.id = contadorId++;
        this.nome = nome;
        this.quantidadeEstoque = quantidadeEstoque;
        this.precoUnitario = precoUnitario;
    }

    public void darBaixa(int quantidade) throws EstoqueInsuficienteException {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        if (quantidade > quantidadeEstoque) {
            throw new EstoqueInsuficienteException(
                    String.format("Estoque insuficiente para '%s'. Disponível: %d, solicitado: %d",
                            nome, quantidadeEstoque, quantidade));
        }
        quantidadeEstoque -= quantidade;
    }

    public void repor(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        quantidadeEstoque += quantidade;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }

    @Override
    public String toString() {
        return String.format("Produto{id=%d, nome='%s', estoque=%d, preco=R$%.2f}",
                id, nome, quantidadeEstoque, precoUnitario);
    }
}
