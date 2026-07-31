package com.salao.repository;

import com.salao.model.Agendamento;
import com.salao.model.Cliente;
import com.salao.model.Profissional;
import com.salao.model.StatusAgendamento;

import java.util.List;
import java.util.Map;

public interface AgendamentoRepository {
    Agendamento salvar(Agendamento agendamento);
    List<Agendamento> listarTodos();
    List<Agendamento> listarPorCliente(Cliente cliente);
    List<Agendamento> listarAtivosPorProfissional(Profissional profissional);
    Map<StatusAgendamento, Long> contarPorStatus();
    int proximoId();
}
