package com.salao.factory;

import com.salao.repository.*;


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
