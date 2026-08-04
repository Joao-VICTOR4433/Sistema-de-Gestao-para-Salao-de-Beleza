package com.salao.facade;

import com.salao.composite.ComponenteServico;
import com.salao.exception.ConflitoAgendamentoException;
import com.salao.exception.EstoqueInsuficienteException;
import com.salao.factory.NotificadorFactory;
import com.salao.factory.RepositorioFactory;
import com.salao.factory.RepositorioFactory.TipoPersistencia;
import com.salao.factory.TipoNotificacao;
import com.salao.model.*;
import com.salao.nullobject.IProfissional;
import com.salao.observer.Observador;
import com.salao.service.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;


public class SalaoFacade {

    private static SalaoFacade instance;

    private final ClienteService clienteService;
    private final ProfissionalService profissionalService;
    private final ServicoService servicoService;
    private final ProdutoService produtoService;
    private final AgendamentoService agendamentoService;
    private final PagamentoService pagamentoService;
    private final RelatorioService relatorioService;

    private SalaoFacade() {
        TipoPersistencia persistencia = TipoPersistencia.CSV;

        this.clienteService = new ClienteService(RepositorioFactory.criarClienteRepository(persistencia));
        this.profissionalService = new ProfissionalService(RepositorioFactory.criarProfissionalRepository(persistencia));
        this.servicoService = new ServicoService(RepositorioFactory.criarServicoRepository(persistencia));
        this.produtoService = new ProdutoService(RepositorioFactory.criarProdutoRepository(persistencia));
        this.agendamentoService = new AgendamentoService(RepositorioFactory.criarAgendamentoRepository(persistencia));
        this.pagamentoService = new PagamentoService(RepositorioFactory.criarPagamentoRepository(persistencia));
        this.relatorioService = new RelatorioService(pagamentoService, produtoService);

        agendamentoService.registrarObservador(NotificadorFactory.criarNotificador(TipoNotificacao.EMAIL));
    }

    public static synchronized SalaoFacade getInstance() {
        if (instance == null) {
            instance = new SalaoFacade();
        }
        return instance;
    }


    public Cliente cadastrarCliente(String nome, String telefone, String email) {
        return clienteService.cadastrarCliente(nome, telefone, email);
    }

    public Profissional cadastrarProfissional(String nome, String especialidade) {
        return profissionalService.cadastrarProfissional(nome, especialidade);
    }

    public IProfissional buscarProfissional(int id) {
        return profissionalService.buscarPorId(id);
    }

    public Servico cadastrarServico(String nome, double preco, int duracaoMinutos) {
        return servicoService.cadastrarServico(nome, preco, duracaoMinutos);
    }

    public Produto cadastrarProduto(String nome, int quantidadeEstoque, double precoUnitario) {
        return produtoService.cadastrarProduto(nome, quantidadeEstoque, precoUnitario);
    }


    public Agendamento agendarHorario(Cliente cliente, Profissional profissional,
                                       ComponenteServico servico, LocalDateTime dataHora)
            throws ConflitoAgendamentoException {
        return agendamentoService.agendarHorario(cliente, profissional, servico, dataHora);
    }

    public void concluirAtendimento(Agendamento agendamento) {
        agendamentoService.concluirAtendimento(agendamento);
    }

    public void cancelarAgendamento(Agendamento agendamento) {
        agendamentoService.cancelarAgendamento(agendamento);
    }

    public void registrarObservadorAgendamento(Observador observador) {
        agendamentoService.registrarObservador(observador);
    }


    public Pagamento registrarPagamento(Agendamento agendamento, com.salao.strategy.FormaPagamentoStrategy forma) {
        return pagamentoService.registrarPagamento(agendamento, forma);
    }


    public void venderProduto(Produto produto, int quantidade) throws EstoqueInsuficienteException {
        produtoService.venderProduto(produto, quantidade);
    }


    public List<Agendamento> historicoDoCliente(Cliente cliente) {
        return agendamentoService.historicoDoCliente(cliente);
    }

    public double faturamentoTotal() {
        return relatorioService.faturamentoTotal();
    }

    public Double ultimoValorRelatorioFinanceiroPersistido() {
        return relatorioService.ultimoValorPersistido();
    }

    public Map<StatusAgendamento, Long> agendamentosPorStatus() {
        return agendamentoService.agendamentosPorStatus();
    }

    public List<Cliente> getClientes() {
        return clienteService.listarTodos();
    }

    public List<Profissional> getProfissionais() {
        return profissionalService.listarTodos();
    }

    public List<Servico> getServicos() {
        return servicoService.listarTodos();
    }

    public List<Produto> getProdutos() {
        return produtoService.listarTodos();
    }

    public List<Agendamento> getAgendamentos() {
        return agendamentoService.listarTodos();
    }
}
