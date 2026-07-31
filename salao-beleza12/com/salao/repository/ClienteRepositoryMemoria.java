package com.salao.repository;

import com.salao.model.Cliente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/** Implementação em memória (lista) do ClienteRepository. */
public class ClienteRepositoryMemoria implements ClienteRepository {

    private final List<Cliente> clientes = new ArrayList<>();

    @Override
    public Cliente salvar(Cliente cliente) {
        clientes.add(cliente);
        return cliente;
    }

    @Override
    public Optional<Cliente> buscarPorId(int id) {
        return clientes.stream().filter(c -> c.getId() == id).findFirst();
    }

    @Override
    public List<Cliente> listarTodos() {
        return Collections.unmodifiableList(clientes);
    }
}
