package com.salao.repository;

import com.salao.model.Produto;

import java.util.List;

public interface ProdutoRepository {
    Produto salvar(Produto produto);
    List<Produto> listarTodos();
}
