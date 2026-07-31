package com.salao.model;

import com.salao.nullobject.IProfissional;

/**
 * Representa um profissional (cabeleireiro, manicure, esteticista etc.)
 * que presta serviços no salão. Implementa IProfissional para poder ser
 * tratado de forma polimórfica junto com ProfissionalNulo (Null Object).
 */
public class Profissional implements IProfissional {

    private static int contadorId = 1;

    private final int id;
    private String nome;
    private String especialidade;

    public Profissional(String nome, String especialidade) {
        this.id = contadorId++;
        this.nome = nome;
        this.especialidade = especialidade;
    }

    @Override
    public int getId() { return id; }

    @Override
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }

    @Override
    public boolean isNulo() { return false; }

    @Override
    public String toString() {
        return String.format("Profissional{id=%d, nome='%s', especialidade='%s'}",
                id, nome, especialidade);
    }
}
