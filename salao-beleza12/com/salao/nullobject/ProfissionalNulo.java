package com.salao.nullobject;

/**
 * PADRÃO DE PROJETO: NULL OBJECT (implementação nula)
 * -----------------------------------------------------
 * Representa a "ausência" de um profissional de forma segura. É devolvido
 * por ProfissionalRepository.buscarPorId quando nenhum profissional é
 * encontrado com o id informado.
 */
public final class ProfissionalNulo implements IProfissional {

    public static final ProfissionalNulo INSTANCIA = new ProfissionalNulo();

    private ProfissionalNulo() {
    }

    @Override
    public int getId() {
        return -1;
    }

    @Override
    public String getNome() {
        return "Profissional não encontrado";
    }

    @Override
    public String getEspecialidade() {
        return "N/A";
    }

    @Override
    public boolean isNulo() {
        return true;
    }

    @Override
    public String toString() {
        return "ProfissionalNulo{}";
    }
}
