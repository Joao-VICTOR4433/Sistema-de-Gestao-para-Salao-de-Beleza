package com.salao.controller;

import com.salao.composite.ComponenteServico;
import com.salao.exception.ConflitoAgendamentoException;
import com.salao.facade.SalaoFacade;
import com.salao.model.Agendamento;
import com.salao.model.Cliente;
import com.salao.model.Profissional;
import com.salao.model.StatusAgendamento;
import com.salao.observer.Observador;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class AgendamentoController {
    private final SalaoFacade facade = SalaoFacade.getInstance();

    public Agendamento agendar(Cliente cliente, Profissional profissional,
                                ComponenteServico servico, LocalDateTime dataHora)
            throws ConflitoAgendamentoException {
        return facade.agendarHorario(cliente, profissional, servico, dataHora);
    }

    public void concluir(Agendamento agendamento) {
        facade.concluirAtendimento(agendamento);
    }

    public void cancelar(Agendamento agendamento) {
        facade.cancelarAgendamento(agendamento);
    }

    public void registrarNotificador(Observador observador) {
        facade.registrarObservadorAgendamento(observador);
    }

    public List<Agendamento> historicoDoCliente(Cliente cliente) {
        return facade.historicoDoCliente(cliente);
    }

    public Map<StatusAgendamento, Long> agendamentosPorStatus() {
        return facade.agendamentosPorStatus();
    }

    public List<Agendamento> listarTodos() {
        return facade.getAgendamentos();
    }
}
