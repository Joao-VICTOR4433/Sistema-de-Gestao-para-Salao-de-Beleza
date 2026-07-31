package com.salao.repository;

import com.salao.model.Servico;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ServicoRepositoryMemoria implements ServicoRepository {

    private final List<Servico> servicos = new ArrayList<>();

    @Override
    public Servico salvar(Servico servico) {
        servicos.add(servico);
        return servico;
    }

    @Override
    public List<Servico> listarTodos() {
        return Collections.unmodifiableList(servicos);
    }
}
