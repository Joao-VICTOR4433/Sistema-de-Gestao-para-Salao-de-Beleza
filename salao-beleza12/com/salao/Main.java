package com.salao;

import com.salao.adapter.SistemaSmsLegado;
import com.salao.adapter.SmsLegadoAdapter;
import com.salao.composite.PacoteServico;
import com.salao.controller.*;
import com.salao.exception.ConflitoAgendamentoException;
import com.salao.exception.EstoqueInsuficienteException;
import com.salao.model.*;
import com.salao.nullobject.IProfissional;
import com.salao.strategy.*;
import com.salao.view.SalaoConsoleView;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Classe de demonstração do Sistema de Gestão para Salão de Beleza.
 * Orquestra Controllers + View (a View nunca acessa Facade/Service
 * diretamente) e exercita todos os padrões de projeto aplicados:
 *   GoF criacionais: Singleton (SalaoFacade), Factory Method
 *      (NotificadorFactory, RepositorioFactory)
 *   GoF comportamentais: Strategy (formas de pagamento), Observer
 *      (notificações de agendamento), Null Object (busca de profissional)
 *   GoF estruturais: Facade (SalaoFacade), Adapter (SmsLegadoAdapter),
 *      Composite (PacoteServico)
 */
public class Main {

    public static void main(String[] args) {

        SalaoConsoleView view = new SalaoConsoleView();
        ClienteController clienteController = new ClienteController();
        ProfissionalController profissionalController = new ProfissionalController();
        ServicoController servicoController = new ServicoController();
        ProdutoController produtoController = new ProdutoController();
        AgendamentoController agendamentoController = new AgendamentoController();
        PagamentoController pagamentoController = new PagamentoController();
        RelatorioController relatorioController = new RelatorioController();

        view.exibirTitulo("SISTEMA DE GESTÃO PARA SALÃO DE BELEZA");

        // -------------------------------------------------------
        // 1. Cadastros básicos
        // -------------------------------------------------------
        view.exibirSecao("Cadastrando clientes, profissionais, serviços e produtos...");

        Cliente maria = clienteController.cadastrar("Maria Silva", "(83) 99999-0001", "maria@email.com");
        Cliente joana = clienteController.cadastrar("Joana Souza", "(83) 99999-0002", "joana@email.com");

        Profissional ana = profissionalController.cadastrar("Ana Paula", "Cabeleireira");
        Profissional carla = profissionalController.cadastrar("Carla Dias", "Manicure");

        Servico corte = servicoController.cadastrar("Corte de Cabelo", 80.00, 60);
        Servico manicure = servicoController.cadastrar("Manicure Completa", 45.00, 40);
        Servico coloracao = servicoController.cadastrar("Coloração", 150.00, 120);

        Produto shampoo = produtoController.cadastrar("Shampoo Profissional 1L", 10, 55.00);

        view.exibir(maria);
        view.exibir(joana);
        view.exibir(ana);
        view.exibir(carla);
        view.exibir(corte);
        view.exibir(manicure);
        view.exibir(coloracao);
        view.exibir(shampoo);

        // -------------------------------------------------------
        // 2. Composite: pacote de serviços "Dia da Noiva"
        // -------------------------------------------------------
        view.exibirSecao("Padrão Composite: montando o pacote 'Dia da Noiva'...");
        PacoteServico diaDaNoiva = new PacoteServico("Dia da Noiva");
        diaDaNoiva.adicionar(corte);
        diaDaNoiva.adicionar(manicure);
        diaDaNoiva.adicionar(coloracao);
        view.exibir(diaDaNoiva);

        // -------------------------------------------------------
        // 3. Null Object: buscando um profissional que não existe
        // -------------------------------------------------------
        view.exibirSecao("Padrão Null Object: buscando profissional com id inexistente...");
        IProfissional naoEncontrado = profissionalController.buscarPorId(9999);
        view.exibirProfissionalNaoEncontrado(naoEncontrado);

        // -------------------------------------------------------
        // 4. Observer + Adapter: registrando notificadores extras
        // -------------------------------------------------------
        view.exibirSecao("Padrões Observer + Adapter: registrando SMS via API legada...");
        agendamentoController.registrarNotificador(new SmsLegadoAdapter(new SistemaSmsLegado()));

        // -------------------------------------------------------
        // 5. Agendamentos
        // -------------------------------------------------------
        view.exibirSecao("Realizando agendamentos...");

        LocalDateTime hoje14h = LocalDateTime.now().withHour(14).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime hoje15h = LocalDateTime.now().withHour(15).withMinute(0).withSecond(0).withNano(0);

        Agendamento agendamentoMaria = null;
        try {
            agendamentoMaria = agendamentoController.agendar(maria, ana, corte, hoje14h);
            view.exibir("Agendado: " + agendamentoMaria);
        } catch (ConflitoAgendamentoException e) {
            view.exibirErro("Erro ao agendar", e.getMessage());
        }

        Agendamento agendamentoJoana = null;
        try {
            agendamentoJoana = agendamentoController.agendar(joana, carla, manicure, hoje14h);
            view.exibir("Agendado: " + agendamentoJoana);
        } catch (ConflitoAgendamentoException e) {
            view.exibirErro("Erro ao agendar", e.getMessage());
        }

        view.exibirSecao("Tentando agendar horário conflitante de propósito...");
        try {
            agendamentoController.agendar(joana, ana, coloracao, hoje14h.plusMinutes(30));
            view.exibir("Isso não deveria ser exibido!");
        } catch (ConflitoAgendamentoException e) {
            view.exibir("Conflito detectado com sucesso: " + e.getMessage());
        }

        Agendamento segundoAgendamentoMaria = null;
        try {
            segundoAgendamentoMaria = agendamentoController.agendar(maria, ana, coloracao, hoje15h);
            view.exibir("Agendado: " + segundoAgendamentoMaria);
        } catch (ConflitoAgendamentoException e) {
            view.exibirErro("Erro ao agendar", e.getMessage());
        }

        // -------------------------------------------------------
        // 6. Pagamentos usando diferentes estratégias (Strategy)
        // -------------------------------------------------------
        view.exibirSecao("Concluindo atendimentos e registrando pagamentos...");

        if (agendamentoMaria != null) {
            agendamentoController.concluir(agendamentoMaria);
            Pagamento pagamentoMaria = pagamentoController.registrar(agendamentoMaria, new PagamentoDinheiroStrategy());
            view.exibir(pagamentoMaria);
        }

        if (agendamentoJoana != null) {
            agendamentoController.concluir(agendamentoJoana);
            Pagamento pagamentoJoana = pagamentoController.registrar(agendamentoJoana, new PagamentoPixStrategy());
            view.exibir(pagamentoJoana);
        }

        if (segundoAgendamentoMaria != null) {
            agendamentoController.concluir(segundoAgendamentoMaria);
            FormaPagamentoStrategy credito3x = new PagamentoCartaoCreditoStrategy(3);
            Pagamento pagamentoColoracao = pagamentoController.registrar(segundoAgendamentoMaria, credito3x);
            view.exibir(pagamentoColoracao);
        }

        FormaPagamentoStrategy debito = new PagamentoCartaoDebitoStrategy();
        view.exibir("\nSimulação de valor no débito para um serviço de R$100,00: R$"
                + debito.calcularValorFinal(100.00) + " (" + debito.getDescricao() + ")");

        // -------------------------------------------------------
        // 7. Controle de estoque
        // -------------------------------------------------------
        view.exibirSecao("Controlando estoque de produtos...");
        try {
            produtoController.vender(shampoo, 3);
            view.exibir("Venda realizada. " + shampoo);

            produtoController.vender(shampoo, 20); // Deve falhar.
        } catch (EstoqueInsuficienteException e) {
            view.exibirErro("Erro na venda", e.getMessage());
        }

        // -------------------------------------------------------
        // 8. Histórico do cliente
        // -------------------------------------------------------
        view.exibirSecao("Histórico de atendimentos de Maria Silva:");
        List<Agendamento> historicoMaria = agendamentoController.historicoDoCliente(maria);
        view.exibirHistorico(historicoMaria);

        // -------------------------------------------------------
        // 9. Relatórios
        // -------------------------------------------------------
        view.exibirSecao("Relatório financeiro e de agendamentos:");
        view.exibirFaturamento(relatorioController.faturamentoTotal());

        Map<StatusAgendamento, Long> porStatus = agendamentoController.agendamentosPorStatus();
        view.exibirPorStatus(porStatus);

        System.out.println("\n=====================================================");
        System.out.println(" FIM DA SIMULAÇÃO");
        System.out.println("=====================================================");
    }
}
