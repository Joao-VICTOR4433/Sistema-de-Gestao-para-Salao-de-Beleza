package com.salao.controller;

import com.salao.facade.SalaoFacade;
import com.salao.model.Cliente;

public class ClienteController {
    private final SalaoFacade facade = SalaoFacade.getInstance();

    public Cliente cadastrar(String nome, String telefone, String email) {
        return facade.cadastrarCliente(nome, telefone, email);
    }
}
