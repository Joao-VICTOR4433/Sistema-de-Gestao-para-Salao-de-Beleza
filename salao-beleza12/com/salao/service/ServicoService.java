package com.salao.service;

import com.salao.model.Servico;
import com.salao.repository.ServicoRepository;

import java.util.List;

public class ServicoService {

    private final ServicoRepository servicoRepository;

    public ServicoService(ServicoRepository servicoRepository) {
        this.servicoRepository = servicoRepository;
    }

    public Servico cadastrarServico(String nome, double preco, int duracaoMinutos) {
        Servico servico = new Servico(nome, preco, duracaoMinutos);
        return servicoRepository.salvar(servico);
    }

    public List<Servico> listarTodos() {
        return servicoRepository.listarTodos();
    }
}
