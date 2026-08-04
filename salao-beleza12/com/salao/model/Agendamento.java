package com.salao.model;

import com.salao.composite.ComponenteServico;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Agendamento {

    private static final DateTimeFormatter FORMATADOR =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final int id;
    private final Cliente cliente;
    private final Profissional profissional;
    private final ComponenteServico servico;
    private final LocalDateTime dataHora;
    private StatusAgendamento status;

    public Agendamento(int id, Cliente cliente, Profissional profissional,
                        ComponenteServico servico, LocalDateTime dataHora) {
        this.id = id;
        this.cliente = cliente;
        this.profissional = profissional;
        this.servico = servico;
        this.dataHora = dataHora;
        this.status = StatusAgendamento.AGENDADO;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Profissional getProfissional() { return profissional; }
    public ComponenteServico getServico() { return servico; }
    public LocalDateTime getDataHora() { return dataHora; }
    public StatusAgendamento getStatus() { return status; }
    public void setStatus(StatusAgendamento status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Agendamento{id=%d, cliente='%s', profissional='%s', servico='%s', data=%s, status=%s}",
                id, cliente.getNome(), profissional.getNome(), servico.getNome(),
                dataHora.format(FORMATADOR), status);
    }
}
