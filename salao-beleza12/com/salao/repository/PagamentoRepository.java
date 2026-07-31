package com.salao.repository;

import com.salao.model.Pagamento;

import java.util.List;

public interface PagamentoRepository {
    Pagamento salvar(Pagamento pagamento);
    List<Pagamento> listarTodos();
}
