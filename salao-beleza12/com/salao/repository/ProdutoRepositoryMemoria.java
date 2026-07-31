package com.salao.repository;

import com.salao.model.Produto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProdutoRepositoryMemoria implements ProdutoRepository {

    private final List<Produto> produtos = new ArrayList<>();

    @Override
    public Produto salvar(Produto produto) {
        produtos.add(produto);
        return produto;
    }

    @Override
    public List<Produto> listarTodos() {
        return Collections.unmodifiableList(produtos);
    }
}
