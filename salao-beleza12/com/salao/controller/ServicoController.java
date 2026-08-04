package com.salao.controller;

import com.salao.facade.SalaoFacade;
import com.salao.model.Servico;

import java.util.List;

public class ServicoController {
    private final SalaoFacade facade = SalaoFacade.getInstance();

    public Servico cadastrar(String nome, double preco, int duracaoMinutos) {
        return facade.cadastrarServico(nome, preco, duracaoMinutos);
    }

    public List<Servico> listarTodos() {
        return facade.getServicos();
    }
}
