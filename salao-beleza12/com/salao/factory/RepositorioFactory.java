package com.salao.factory;

import com.salao.repository.*;


public class RepositorioFactory {

    public enum TipoPersistencia {
        MEMORIA,
        CSV
    }

    private RepositorioFactory() {
    }

    public static ClienteRepository criarClienteRepository(TipoPersistencia tipo) {
        if (tipo == TipoPersistencia.CSV) {
            return new ClienteRepositoryArquivo();
        }
        return new ClienteRepositoryMemoria();
    }

    public static ProfissionalRepository criarProfissionalRepository(TipoPersistencia tipo) {
        if (tipo == TipoPersistencia.CSV) {
            return new ProfissionalRepositoryArquivo();
        }
        return new ProfissionalRepositoryMemoria();
    }

    public static ServicoRepository criarServicoRepository(TipoPersistencia tipo) {
        if (tipo == TipoPersistencia.CSV) {
            return new ServicoRepositoryArquivo();
        }
        return new ServicoRepositoryMemoria();
    }

    public static ProdutoRepository criarProdutoRepository(TipoPersistencia tipo) {
        if (tipo == TipoPersistencia.CSV) {
            return new ProdutoRepositoryArquivo();
        }
        return new ProdutoRepositoryMemoria();
    }

    public static AgendamentoRepository criarAgendamentoRepository(TipoPersistencia tipo) {
        if (tipo == TipoPersistencia.CSV) {
            return new AgendamentoRepositoryArquivo();
        }
        return new AgendamentoRepositoryMemoria();
    }

    public static PagamentoRepository criarPagamentoRepository(TipoPersistencia tipo) {
        if (tipo == TipoPersistencia.CSV) {
            return new PagamentoRepositoryArquivo();
        }
        return new PagamentoRepositoryMemoria();
    }
}
