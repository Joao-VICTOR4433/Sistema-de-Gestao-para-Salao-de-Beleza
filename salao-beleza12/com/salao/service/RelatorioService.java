package com.salao.service;

import com.salao.model.Pagamento;
import com.salao.repository.RelatorioFinanceiroRepository;
import com.salao.repository.RelatorioFinanceiroRepositoryArquivo;

public class RelatorioService {

    private final PagamentoService pagamentoService;
    private final ProdutoService produtoService;
    private final RelatorioFinanceiroRepository relatorioFinanceiroRepository;

    public RelatorioService(PagamentoService pagamentoService, ProdutoService produtoService) {
        this.pagamentoService = pagamentoService;
        this.produtoService = produtoService;
        this.relatorioFinanceiroRepository = new RelatorioFinanceiroRepositoryArquivo();
    }

    public double faturamentoTotal() {
        double total = 0.0;
        for (Pagamento p : pagamentoService.listarTodos()) {
            total += p.getValorFinal();
        }
        total += produtoService.getTotalVendas();
        relatorioFinanceiroRepository.salvar(total);
        return total;
    }

    public Double ultimoValorPersistido() {
        return relatorioFinanceiroRepository.buscarUltimoValor();
    }
}
