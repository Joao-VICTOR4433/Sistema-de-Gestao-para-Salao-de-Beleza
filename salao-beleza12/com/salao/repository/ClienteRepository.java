package com.salao.repository;

import com.salao.model.Cliente;

import java.util.List;
import java.util.Optional;

/**
 * PADRÃO ARQUITETURAL: REPOSITORY / DAO
 * ----------------------------------------
 * Isola o restante do sistema da forma como os dados de Cliente são
 * persistidos. A camada de serviço depende apenas desta interface; a
 * implementação concreta (em memória, JSON, banco de dados etc.) pode ser
 * trocada sem impactar regras de negócio.
 */
public interface ClienteRepository {
    Cliente salvar(Cliente cliente);
    Optional<Cliente> buscarPorId(int id);
    List<Cliente> listarTodos();
}
