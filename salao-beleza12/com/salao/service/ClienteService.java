package com.salao.service;

import com.salao.model.Cliente;
import com.salao.repository.ClienteRepository;

import java.util.List;

public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente cadastrarCliente(String nome, String telefone, String email) {
        Cliente cliente = new Cliente(nome, telefone, email);
        return clienteRepository.salvar(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.listarTodos();
    }
}
