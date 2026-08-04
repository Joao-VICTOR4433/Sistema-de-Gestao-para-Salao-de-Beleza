package com.salao.repository;

import com.salao.model.Profissional;
import com.salao.nullobject.IProfissional;

import java.util.List;


public interface ProfissionalRepository {
    Profissional salvar(Profissional profissional);
    IProfissional buscarPorId(int id);
    List<Profissional> listarTodos();
}
