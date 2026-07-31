package com.salao.repository;

import com.salao.model.Profissional;
import com.salao.nullobject.IProfissional;
import com.salao.nullobject.ProfissionalNulo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProfissionalRepositoryMemoria implements ProfissionalRepository {

    private final List<Profissional> profissionais = new ArrayList<>();

    @Override
    public Profissional salvar(Profissional profissional) {
        profissionais.add(profissional);
        return profissional;
    }

    @Override
    public IProfissional buscarPorId(int id) {
        for (Profissional p : profissionais) {
            if (p.getId() == id) {
                return p;
            }
        }
        return ProfissionalNulo.INSTANCIA;
    }

    @Override
    public List<Profissional> listarTodos() {
        return Collections.unmodifiableList(profissionais);
    }
}
