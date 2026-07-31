package com.salao.repository;

import com.salao.model.Servico;

import java.util.List;

public interface ServicoRepository {
    Servico salvar(Servico servico);
    List<Servico> listarTodos();
}
