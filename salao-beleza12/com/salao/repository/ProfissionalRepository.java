package com.salao.repository;

import com.salao.model.Profissional;
import com.salao.nullobject.IProfissional;

import java.util.List;

/**
 * Note que buscarPorId retorna IProfissional (nunca null): quando não há
 * profissional com o id informado, devolve ProfissionalNulo (padrão
 * Null Object), evitando checagens de null espalhadas pelo sistema.
 */
public interface ProfissionalRepository {
    Profissional salvar(Profissional profissional);
    IProfissional buscarPorId(int id);
    List<Profissional> listarTodos();
}
