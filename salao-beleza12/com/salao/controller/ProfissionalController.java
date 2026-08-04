package com.salao.controller;

import com.salao.facade.SalaoFacade;
import com.salao.model.Profissional;
import com.salao.nullobject.IProfissional;

import java.util.List;

public class ProfissionalController {
    private final SalaoFacade facade = SalaoFacade.getInstance();

    public Profissional cadastrar(String nome, String especialidade) {
        return facade.cadastrarProfissional(nome, especialidade);
    }

    public IProfissional buscarPorId(int id) {
        return facade.buscarProfissional(id);
    }

    public List<Profissional> listarTodos() {
        return facade.getProfissionais();
    }
}
