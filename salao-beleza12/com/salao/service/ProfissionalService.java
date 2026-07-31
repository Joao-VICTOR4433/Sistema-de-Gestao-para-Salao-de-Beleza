package com.salao.service;

import com.salao.model.Profissional;
import com.salao.nullobject.IProfissional;
import com.salao.repository.ProfissionalRepository;

import java.util.List;

public class ProfissionalService {

    private final ProfissionalRepository profissionalRepository;

    public ProfissionalService(ProfissionalRepository profissionalRepository) {
        this.profissionalRepository = profissionalRepository;
    }

    public Profissional cadastrarProfissional(String nome, String especialidade) {
        Profissional profissional = new Profissional(nome, especialidade);
        return profissionalRepository.salvar(profissional);
    }

    /** Nunca retorna null: usa Null Object quando o id não existe. */
    public IProfissional buscarPorId(int id) {
        return profissionalRepository.buscarPorId(id);
    }

    public List<Profissional> listarTodos() {
        return profissionalRepository.listarTodos();
    }
}
