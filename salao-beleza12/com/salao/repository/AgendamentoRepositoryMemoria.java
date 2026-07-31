package com.salao.repository;

import com.salao.model.Agendamento;
import com.salao.model.Cliente;
import com.salao.model.Profissional;
import com.salao.model.StatusAgendamento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AgendamentoRepositoryMemoria implements AgendamentoRepository {

    private final List<Agendamento> agendamentos = new ArrayList<>();
    private int proximoId = 1;

    @Override
    public Agendamento salvar(Agendamento agendamento) {
        agendamentos.add(agendamento);
        return agendamento;
    }

    @Override
    public List<Agendamento> listarTodos() {
        return Collections.unmodifiableList(agendamentos);
    }

    @Override
    public List<Agendamento> listarPorCliente(Cliente cliente) {
        List<Agendamento> historico = new ArrayList<>();
        for (Agendamento a : agendamentos) {
            if (a.getCliente().equals(cliente)) {
                historico.add(a);
            }
        }
        return historico;
    }

    @Override
    public List<Agendamento> listarAtivosPorProfissional(Profissional profissional) {
        List<Agendamento> ativos = new ArrayList<>();
        for (Agendamento a : agendamentos) {
            if (a.getProfissional().equals(profissional) && a.getStatus() != StatusAgendamento.CANCELADO) {
                ativos.add(a);
            }
        }
        return ativos;
    }

    @Override
    public Map<StatusAgendamento, Long> contarPorStatus() {
        Map<StatusAgendamento, Long> mapa = new LinkedHashMap<>();
        for (StatusAgendamento status : StatusAgendamento.values()) {
            long total = agendamentos.stream().filter(a -> a.getStatus() == status).count();
            mapa.put(status, total);
        }
        return mapa;
    }

    @Override
    public int proximoId() {
        return proximoId++;
    }
}
