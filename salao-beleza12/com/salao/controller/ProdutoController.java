package com.salao.controller;

import com.salao.exception.EstoqueInsuficienteException;
import com.salao.facade.SalaoFacade;
import com.salao.model.Produto;

import java.util.List;

public class ProdutoController {
    private final SalaoFacade facade = SalaoFacade.getInstance();

    public Produto cadastrar(String nome, int quantidadeEstoque, double precoUnitario) {
        return facade.cadastrarProduto(nome, quantidadeEstoque, precoUnitario);
    }

    public void vender(Produto produto, int quantidade) throws EstoqueInsuficienteException {
        facade.venderProduto(produto, quantidade);
    }

    public List<Produto> listarTodos() {
        return facade.getProdutos();
    }
}
