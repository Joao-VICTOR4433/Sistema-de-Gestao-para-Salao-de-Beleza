package com.salao.service;

import com.salao.composite.ComponenteServico;
import com.salao.exception.ConflitoAgendamentoException;
import com.salao.model.Agendamento;
import com.salao.model.Cliente;
import com.salao.model.Profissional;
import com.salao.model.StatusAgendamento;
import com.salao.observer.AgendamentoObservavel;
import com.salao.observer.Observador;
import com.salao.repository.AgendamentoRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Regras de negócio de agendamento: checagem de conflito de horário
 * (mesmo profissional, intervalo sobreposto) e disparo de notificações
 * (padrão Observer) sempre que o status de um agendamento muda.
 */
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final AgendamentoObservavel observavel = new AgendamentoObservavel();

    public AgendamentoService(AgendamentoRepository agendamentoRepository) {
        this.agendamentoRepository = agendamentoRepository;
    }

    public void registrarObservador(Observador observador) {
        observavel.adicionarObservador(observador);
    }

    public Agendamento agendarHorario(Cliente cliente, Profissional profissional,
                                       ComponenteServico servico, LocalDateTime dataHora)
            throws ConflitoAgendamentoException {

        for (Agendamento existente : agendamentoRepository.listarAtivosPorProfissional(profissional)) {
            if (horariosConflitam(existente, dataHora, servico.getDuracaoMinutos())) {
                throw new ConflitoAgendamentoException(String.format(
                        "Conflito de horário: %s já está ocupado(a) das %s às %s.",
                        profissional.getNome(),
                        existente.getDataHora(),
                        existente.getDataHora().plusMinutes(existente.getServico().getDuracaoMinutos())
                ));
            }
        }

        Agendamento agendamento = new Agendamento(
                agendamentoRepository.proximoId(), cliente, profissional, servico, dataHora);
        agendamentoRepository.salvar(agendamento);
        observavel.notificarObservadores(agendamento);
        return agendamento;
    }

    private boolean horariosConflitam(Agendamento existente, LocalDateTime novoInicio, int duracaoNovoMinutos) {
        LocalDateTime inicioExistente = existente.getDataHora();
        LocalDateTime fimExistente = inicioExistente.plusMinutes(existente.getServico().getDuracaoMinutos());
        LocalDateTime fimNovo = novoInicio.plusMinutes(duracaoNovoMinutos);
        return novoInicio.isBefore(fimExistente) && inicioExistente.isBefore(fimNovo);
    }

    public void concluirAtendimento(Agendamento agendamento) {
        agendamento.setStatus(StatusAgendamento.CONCLUIDO);
        observavel.notificarObservadores(agendamento);
    }

    public void cancelarAgendamento(Agendamento agendamento) {
        agendamento.setStatus(StatusAgendamento.CANCELADO);
        observavel.notificarObservadores(agendamento);
    }

    public List<Agendamento> historicoDoCliente(Cliente cliente) {
        return agendamentoRepository.listarPorCliente(cliente);
    }

    public List<Agendamento> listarTodos() {
        return agendamentoRepository.listarTodos();
    }

    public Map<StatusAgendamento, Long> agendamentosPorStatus() {
        return agendamentoRepository.contarPorStatus();
    }
}
