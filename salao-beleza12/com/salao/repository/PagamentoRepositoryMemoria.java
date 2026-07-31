package com.salao.repository;

import com.salao.model.Pagamento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PagamentoRepositoryMemoria implements PagamentoRepository {

    private final List<Pagamento> pagamentos = new ArrayList<>();

    @Override
    public Pagamento salvar(Pagamento pagamento) {
        pagamentos.add(pagamento);
        return pagamento;
    }

    @Override
    public List<Pagamento> listarTodos() {
        return Collections.unmodifiableList(pagamentos);
    }
}
