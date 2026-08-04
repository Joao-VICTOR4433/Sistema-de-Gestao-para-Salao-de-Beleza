package com.salao.service;

import com.salao.exception.EstoqueInsuficienteException;
import com.salao.model.Produto;
import com.salao.repository.ProdutoRepository;

import java.util.List;

public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private double totalVendas = 0.0;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto cadastrarProduto(String nome, int quantidadeEstoque, double precoUnitario) {
        Produto produto = new Produto(nome, quantidadeEstoque, precoUnitario);
        return produtoRepository.salvar(produto);
    }

    public void venderProduto(Produto produto, int quantidade) throws EstoqueInsuficienteException {
        produto.darBaixa(quantidade);
        totalVendas += produto.getPrecoUnitario() * quantidade;
    }

    public double getTotalVendas() {
        return totalVendas;
    }

    public List<Produto> listarTodos() {
        return produtoRepository.listarTodos();
    }
}
