package com.salao.controller;

import com.salao.facade.SalaoFacade;
import com.salao.model.Cliente;

import java.util.List;

public class ClienteController {
    private final SalaoFacade facade = SalaoFacade.getInstance();

    public Cliente cadastrar(String nome, String telefone, String email) {
        return facade.cadastrarCliente(nome, telefone, email);
    }

    public List<Cliente> listarTodos() {
        return facade.getClientes();
    }
}
