package com.salao.factory;

import com.salao.repository.*;

/**
 * PADRÃO DE PROJETO: FACTORY METHOD (aplicado à camada de persistência)
 * -------------------------------------------------------------------------
 * Centraliza a criação das implementações concretas de cada Repository.
 * Hoje só existe a variante em memória, mas a camada de serviço nunca
 * instancia "new ClienteRepositoryMemoria()" diretamente — ela pede à
 * fábrica. Isso deixa o sistema pronto para, no futuro, trocar a
 * persistência (JSON, CSV, SQLite) apenas alterando esta classe, sem
 * tocar em service/controller/view.
 */
public class RepositorioFactory {

    public enum TipoPersistencia {
        MEMORIA
    }

    private RepositorioFactory() {
    }

    public static ClienteRepository criarClienteRepository(TipoPersistencia tipo) {
        return new ClienteRepositoryMemoria();
    }

    public static ProfissionalRepository criarProfissionalRepository(TipoPersistencia tipo) {
        return new ProfissionalRepositoryMemoria();
    }

    public static ServicoRepository criarServicoRepository(TipoPersistencia tipo) {
        return new ServicoRepositoryMemoria();
    }

    public static ProdutoRepository criarProdutoRepository(TipoPersistencia tipo) {
        return new ProdutoRepositoryMemoria();
    }

    public static AgendamentoRepository criarAgendamentoRepository(TipoPersistencia tipo) {
        return new AgendamentoRepositoryMemoria();
    }

    public static PagamentoRepository criarPagamentoRepository(TipoPersistencia tipo) {
        return new PagamentoRepositoryMemoria();
    }
}
