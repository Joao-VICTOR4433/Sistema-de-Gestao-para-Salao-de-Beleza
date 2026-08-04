package com.salao;

import com.salao.adapter.SistemaSmsLegado;
import com.salao.adapter.SmsLegadoAdapter;
import com.salao.controller.AgendamentoController;
import com.salao.controller.ClienteController;
import com.salao.controller.PagamentoController;
import com.salao.controller.ProdutoController;
import com.salao.controller.ProfissionalController;
import com.salao.controller.RelatorioController;
import com.salao.controller.ServicoController;
import com.salao.exception.ConflitoAgendamentoException;
import com.salao.exception.EstoqueInsuficienteException;
import com.salao.model.Agendamento;
import com.salao.model.Cliente;
import com.salao.model.Produto;
import com.salao.model.Profissional;
import com.salao.model.Servico;
import com.salao.model.StatusAgendamento;
import com.salao.strategy.FormaPagamentoStrategy;
import com.salao.strategy.PagamentoCartaoCreditoStrategy;
import com.salao.strategy.PagamentoCartaoDebitoStrategy;
import com.salao.strategy.PagamentoDinheiroStrategy;
import com.salao.strategy.PagamentoPixStrategy;
import com.salao.view.SalaoConsoleView;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        SalaoConsoleView view = new SalaoConsoleView();
        Scanner scanner = new Scanner(System.in);

        ClienteController clienteController = new ClienteController();
        ProfissionalController profissionalController = new ProfissionalController();
        ServicoController servicoController = new ServicoController();
        ProdutoController produtoController = new ProdutoController();
        AgendamentoController agendamentoController = new AgendamentoController();
        PagamentoController pagamentoController = new PagamentoController();
        RelatorioController relatorioController = new RelatorioController();

        agendamentoController.registrarNotificador(new SmsLegadoAdapter(new SistemaSmsLegado()));

        boolean executando = true;

        while (executando) {
            view.exibirTitulo("SISTEMA DE GESTÃO PARA SALÃO DE BELEZA");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Cadastrar profissional");
            System.out.println("3 - Cadastrar serviço");
            System.out.println("4 - Cadastrar produto");
            System.out.println("5 - Agendar atendimento");
            System.out.println("6 - Listar dados");
            System.out.println("7 - Vender produto");
            System.out.println("8 - Registrar pagamento");
            System.out.println("9 - Relatório financeiro");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            String entrada;
            try {
                entrada = scanner.nextLine();
            } catch (java.util.NoSuchElementException e) {
                executando = false;
                view.exibir("Sistema encerrado.");
                break;
            }

            int opcao;

            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                view.exibirErro("Entrada inválida", "Digite um número válido.");
                pausar(scanner);
                continue;
            }

            switch (opcao) {
                case 1:
                    cadastrarCliente(scanner, view, clienteController);
                    break;
                case 2:
                    cadastrarProfissional(scanner, view, profissionalController);
                    break;
                case 3:
                    cadastrarServico(scanner, view, servicoController);
                    break;
                case 4:
                    cadastrarProduto(scanner, view, produtoController);
                    break;
                case 5:
                    agendarAtendimento(scanner, view, agendamentoController, clienteController, profissionalController, servicoController);
                    break;
                case 6:
                    listarDados(view, clienteController, profissionalController, servicoController, produtoController);
                    pausar(scanner);
                    break;
                case 7:
                    venderProduto(scanner, view, produtoController);
                    break;
                case 8:
                    registrarPagamento(scanner, view, agendamentoController, pagamentoController);
                    break;
                case 9:
                    relatorioFinanceiro(view, relatorioController, agendamentoController);
                    pausar(scanner);
                    break;
                case 0:
                    executando = false;
                    view.exibir("Sistema encerrado.");
                    break;
                default:
                    view.exibirErro("Opção inválida", "Escolha uma opção do menu.");
                    pausar(scanner);
            }
        }

        scanner.close();
    }

    private static void cadastrarCliente(Scanner scanner, SalaoConsoleView view, ClienteController clienteController) {
        String nome = lerTexto(scanner, "Nome do cliente: ");
        String telefone = lerTexto(scanner, "Telefone: ");
        String email = lerTexto(scanner, "Email: ");

        Cliente cliente = clienteController.cadastrar(nome, telefone, email);
        view.exibir("Cliente cadastrado com sucesso: " + cliente);
        pausar(scanner);
    }

    private static void cadastrarProfissional(Scanner scanner, SalaoConsoleView view, ProfissionalController profissionalController) {
        String nome = lerTexto(scanner, "Nome do profissional: ");
        String especialidade = lerTexto(scanner, "Especialidade: ");

        Profissional profissional = profissionalController.cadastrar(nome, especialidade);
        view.exibir("Profissional cadastrado com sucesso: " + profissional);
        pausar(scanner);
    }

    private static void cadastrarServico(Scanner scanner, SalaoConsoleView view, ServicoController servicoController) {
        String nome = lerTexto(scanner, "Nome do serviço: ");
        double preco = lerDouble(scanner, "Preço: ");
        int duracao = lerInteiro(scanner, "Duração em minutos: ");

        Servico servico = servicoController.cadastrar(nome, preco, duracao);
        view.exibir("Serviço cadastrado com sucesso: " + servico);
        pausar(scanner);
    }

    private static void cadastrarProduto(Scanner scanner, SalaoConsoleView view, ProdutoController produtoController) {
        String nome = lerTexto(scanner, "Nome do produto: ");
        int quantidade = lerInteiro(scanner, "Quantidade em estoque: ");
        double preco = lerDouble(scanner, "Preço unitário: ");

        Produto produto = produtoController.cadastrar(nome, quantidade, preco);
        view.exibir("Produto cadastrado com sucesso: " + produto);
        pausar(scanner);
    }

    private static void agendarAtendimento(Scanner scanner, SalaoConsoleView view,
                                          AgendamentoController agendamentoController,
                                          ClienteController clienteController,
                                          ProfissionalController profissionalController,
                                          ServicoController servicoController) {
        List<Cliente> clientes = clienteController.listarTodos();
        List<Profissional> profissionais = profissionalController.listarTodos();
        List<Servico> servicos = servicoController.listarTodos();

        if (clientes.isEmpty() || profissionais.isEmpty() || servicos.isEmpty()) {
            view.exibirErro("Cadastro incompleto", "Cadastre pelo menos um cliente, um profissional e um serviço.");
            pausar(scanner);
            return;
        }

        Cliente cliente = selecionarCliente(scanner, view, clientes);
        Profissional profissional = selecionarProfissional(scanner, view, profissionais);
        Servico servico = selecionarServico(scanner, view, servicos);
        LocalDateTime dataHora = lerDataHora(scanner);

        try {
            Agendamento agendamento = agendamentoController.agendar(cliente, profissional, servico, dataHora);
            view.exibir("Agendamento realizado com sucesso: " + agendamento);
        } catch (ConflitoAgendamentoException e) {
            view.exibirErro("Erro ao agendar", e.getMessage());
        }

        pausar(scanner);
    }

    private static void listarDados(SalaoConsoleView view,
                                   ClienteController clienteController,
                                   ProfissionalController profissionalController,
                                   ServicoController servicoController,
                                   ProdutoController produtoController) {
        view.exibirSecao("Clientes cadastrados");
        List<Cliente> clientes = clienteController.listarTodos();
        if (clientes.isEmpty()) {
            view.exibir("Nenhum cliente cadastrado.");
        } else {
            for (Cliente cliente : clientes) {
                view.exibir(cliente);
            }
        }

        view.exibirSecao("Profissionais cadastrados");
        List<Profissional> profissionais = profissionalController.listarTodos();
        if (profissionais.isEmpty()) {
            view.exibir("Nenhum profissional cadastrado.");
        } else {
            for (Profissional profissional : profissionais) {
                view.exibir(profissional);
            }
        }

        view.exibirSecao("Serviços cadastrados");
        List<Servico> servicos = servicoController.listarTodos();
        if (servicos.isEmpty()) {
            view.exibir("Nenhum serviço cadastrado.");
        } else {
            for (Servico servico : servicos) {
                view.exibir(servico);
            }
        }

        view.exibirSecao("Produtos cadastrados");
        List<Produto> produtos = produtoController.listarTodos();
        if (produtos.isEmpty()) {
            view.exibir("Nenhum produto cadastrado.");
        } else {
            for (Produto produto : produtos) {
                view.exibir(produto);
            }
        }
    }

    private static void venderProduto(Scanner scanner, SalaoConsoleView view, ProdutoController produtoController) {
        List<Produto> produtos = produtoController.listarTodos();
        if (produtos.isEmpty()) {
            view.exibirErro("Estoque vazio", "Cadastre um produto antes de vender.");
            pausar(scanner);
            return;
        }

        Produto produto = selecionarProduto(scanner, view, produtos);
        int quantidade = lerInteiro(scanner, "Quantidade a vender: ");

        try {
            produtoController.vender(produto, quantidade);
            view.exibir("Venda realizada com sucesso: " + produto);
        } catch (EstoqueInsuficienteException e) {
            view.exibirErro("Erro na venda", e.getMessage());
        }

        pausar(scanner);
    }

    private static void registrarPagamento(Scanner scanner, SalaoConsoleView view,
                                         AgendamentoController agendamentoController,
                                         PagamentoController pagamentoController) {
        List<Agendamento> agendamentos = agendamentoController.listarTodos();
        if (agendamentos.isEmpty()) {
            view.exibirErro("Sem agendamentos", "Cadastre um agendamento antes de registrar pagamento.");
            pausar(scanner);
            return;
        }

        Agendamento agendamento = selecionarAgendamento(scanner, view, agendamentos);
        FormaPagamentoStrategy forma = selecionarFormaPagamento(scanner);

        view.exibir("Pagamento registrado: " + pagamentoController.registrar(agendamento, forma));
        pausar(scanner);
    }

    private static void relatorioFinanceiro(SalaoConsoleView view, RelatorioController relatorioController, AgendamentoController agendamentoController) {
        view.exibirFaturamento(relatorioController.faturamentoTotal());

        Map<StatusAgendamento, Long> porStatus = agendamentoController.agendamentosPorStatus();
        view.exibirPorStatus(porStatus);
    }

    private static Cliente selecionarCliente(Scanner scanner, SalaoConsoleView view, List<Cliente> clientes) {
        System.out.println("Clientes disponíveis:");
        for (Cliente cliente : clientes) {
            System.out.println(cliente.getId() + " - " + cliente.getNome());
        }

        while (true) {
            int id = lerInteiro(scanner, "Digite o ID do cliente: ");
            for (Cliente cliente : clientes) {
                if (cliente.getId() == id) {
                    return cliente;
                }
            }
            view.exibirErro("Cliente inválido", "ID não encontrado. Tente novamente.");
        }
    }

    private static Profissional selecionarProfissional(Scanner scanner, SalaoConsoleView view, List<Profissional> profissionais) {
        System.out.println("Profissionais disponíveis:");
        for (Profissional profissional : profissionais) {
            System.out.println(profissional.getId() + " - " + profissional.getNome());
        }

        while (true) {
            int id = lerInteiro(scanner, "Digite o ID do profissional: ");
            for (Profissional profissional : profissionais) {
                if (profissional.getId() == id) {
                    return profissional;
                }
            }
            view.exibirErro("Profissional inválido", "ID não encontrado. Tente novamente.");
        }
    }

    private static Servico selecionarServico(Scanner scanner, SalaoConsoleView view, List<Servico> servicos) {
        System.out.println("Serviços disponíveis:");
        for (Servico servico : servicos) {
            System.out.println(servico.getId() + " - " + servico.getNome());
        }

        while (true) {
            int id = lerInteiro(scanner, "Digite o ID do serviço: ");
            for (Servico servico : servicos) {
                if (servico.getId() == id) {
                    return servico;
                }
            }
            view.exibirErro("Serviço inválido", "ID não encontrado. Tente novamente.");
        }
    }

    private static Produto selecionarProduto(Scanner scanner, SalaoConsoleView view, List<Produto> produtos) {
        System.out.println("Produtos disponíveis:");
        for (Produto produto : produtos) {
            System.out.println(produto.getId() + " - " + produto.getNome());
        }

        while (true) {
            int id = lerInteiro(scanner, "Digite o ID do produto: ");
            for (Produto produto : produtos) {
                if (produto.getId() == id) {
                    return produto;
                }
            }
            view.exibirErro("Produto inválido", "ID não encontrado. Tente novamente.");
        }
    }

    private static Agendamento selecionarAgendamento(Scanner scanner, SalaoConsoleView view, List<Agendamento> agendamentos) {
        System.out.println("Agendamentos disponíveis:");
        for (Agendamento agendamento : agendamentos) {
            System.out.println(agendamento.getId() + " - " + agendamento.getCliente().getNome() + " / " + agendamento.getServico().getNome());
        }

        while (true) {
            int id = lerInteiro(scanner, "Digite o ID do agendamento: ");
            for (Agendamento agendamento : agendamentos) {
                if (agendamento.getId() == id) {
                    return agendamento;
                }
            }
            view.exibirErro("Agendamento inválido", "ID não encontrado. Tente novamente.");
        }
    }

    private static FormaPagamentoStrategy selecionarFormaPagamento(Scanner scanner) {
        System.out.println("Formas de pagamento:");
        System.out.println("1 - Dinheiro");
        System.out.println("2 - Pix");
        System.out.println("3 - Cartão de débito");
        System.out.println("4 - Cartão de crédito");

        while (true) {
            int opcao = lerInteiro(scanner, "Escolha a forma de pagamento: ");
            switch (opcao) {
                case 1:
                    return new PagamentoDinheiroStrategy();
                case 2:
                    return new PagamentoPixStrategy();
                case 3:
                    return new PagamentoCartaoDebitoStrategy();
                case 4:
                    int parcelas = lerInteiro(scanner, "Número de parcelas: ");
                    return new PagamentoCartaoCreditoStrategy(parcelas);
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    private static LocalDateTime lerDataHora(Scanner scanner) {
        while (true) {
            String valor = lerTexto(scanner, "Data e hora do atendimento (dd/MM/yyyy HH:mm): ");
            try {
                return LocalDateTime.parse(valor, FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use o padrão dd/MM/yyyy HH:mm.");
            }
        }
    }

    private static String lerTexto(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = scanner.nextLine();
            try {
                return Integer.parseInt(valor);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número inteiro.");
            }
        }
    }

    private static double lerDouble(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = scanner.nextLine();
            try {
                return Double.parseDouble(valor.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número decimal.");
            }
        }
    }

    private static void pausar(Scanner scanner) {
        System.out.print("Pressione Enter para continuar...");
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }
}
