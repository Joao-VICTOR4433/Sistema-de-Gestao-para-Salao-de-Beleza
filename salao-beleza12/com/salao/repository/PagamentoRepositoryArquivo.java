package com.salao.repository;

import com.salao.model.Agendamento;
import com.salao.model.Cliente;
import com.salao.model.Pagamento;
import com.salao.model.Profissional;
import com.salao.model.Servico;
import com.salao.strategy.FormaPagamentoStrategy;
import com.salao.strategy.PagamentoDinheiroStrategy;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PagamentoRepositoryArquivo implements PagamentoRepository {

    private static final String NOME_ARQUIVO = "pagamentos";
    private static final String CABECALHO = "id,agendamentoId,valorOriginal,valorFinal,formaPagamento,dataPagamento";

    @Override
    public Pagamento salvar(Pagamento pagamento) {
        List<Pagamento> pagamentos = new ArrayList<>(listarTodos());
        pagamentos.add(pagamento);

        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (Pagamento p : pagamentos) {
            linhas.add(String.join(",",
                    String.valueOf(p.getId()),
                    String.valueOf(p.getAgendamento().getId()),
                    String.valueOf(p.getValorOriginal()),
                    String.valueOf(p.getValorFinal()),
                    escapar(p.getFormaPagamento().getDescricao()),
                    escapar(p.getDataPagamento().toString())
            ));
        }
        ArquivoPersistenciaUtil.salvarLinhas(NOME_ARQUIVO, linhas);
        return pagamento;
    }

    @Override
    public List<Pagamento> listarTodos() {
        List<Pagamento> pagamentos = new ArrayList<>();
        List<String> linhas = ArquivoPersistenciaUtil.carregarLinhas(NOME_ARQUIVO);

        for (String linha : linhas) {
            if (linha == null || linha.isBlank() || isCabecalho(linha)) {
                continue;
            }
            String[] campos = dividirCsv(linha);
            if (campos.length < 6) {
                continue;
            }

            int id = Integer.parseInt(campos[0]);
            int idAgendamento = Integer.parseInt(campos[1]);
            double valorOriginal = Double.parseDouble(campos[2]);
            double valorFinal = Double.parseDouble(campos[3]);
            LocalDateTime dataPagamento = LocalDateTime.parse(removerAspas(campos[5]));

            Agendamento agendamento = buscarAgendamento(idAgendamento);
            if (valorOriginal <= 0.0 && agendamento != null && agendamento.getServico() != null) {
                valorOriginal = agendamento.getServico().getPreco();
            }
            if (valorFinal <= 0.0 && agendamento != null && agendamento.getServico() != null) {
                valorFinal = extrairFormaPagamento(removerAspas(campos[4])).calcularValorFinal(valorOriginal);
            }

            FormaPagamentoStrategy formaPagamento = extrairFormaPagamento(removerAspas(campos[4]));
            pagamentos.add(new Pagamento(id, agendamento != null ? agendamento : new Agendamento(
                    idAgendamento,
                    new Cliente("temp", "", ""),
                    new Profissional("temp", ""),
                    new Servico("temp", valorOriginal, 0),
                    LocalDateTime.now()
            ), valorOriginal, valorFinal, formaPagamento, dataPagamento));
        }
        return pagamentos;
    }

    private static boolean isCabecalho(String linha) {
        if (linha == null || linha.isBlank()) {
            return true;
        }
        String[] campos = dividirCsv(linha);
        return campos.length > 0 && "id".equalsIgnoreCase(campos[0].trim());
    }

    private static String[] dividirCsv(String linha) {
        List<String> campos = new ArrayList<>();
        StringBuilder atual = new StringBuilder();
        boolean entreAspas = false;

        for (int i = 0; i < linha.length(); i++) {
            char c = linha.charAt(i);
            if (c == '"') {
                if (entreAspas && i + 1 < linha.length() && linha.charAt(i + 1) == '"') {
                    atual.append('"');
                    i++;
                } else {
                    entreAspas = !entreAspas;
                }
            } else if (c == ',' && !entreAspas) {
                campos.add(atual.toString());
                atual.setLength(0);
            } else {
                atual.append(c);
            }
        }
        campos.add(atual.toString());
        return campos.toArray(new String[0]);
    }

    private static String escapar(String valor) {
        if (valor == null) {
            return "\"\"";
        }
        String texto = valor.replace("\"", "\"\"");
        return "\"" + texto + "\"";
    }

    private static String removerAspas(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.replace("\"\"", "\"").replace("\"", "");
    }

    private static Agendamento buscarAgendamento(int idAgendamento) {
        for (Agendamento agendamento : new AgendamentoRepositoryArquivo().listarTodos()) {
            if (agendamento.getId() == idAgendamento) {
                return agendamento;
            }
        }
        return null;
    }

    private static FormaPagamentoStrategy extrairFormaPagamento(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            return new PagamentoDinheiroStrategy();
        }
        if (descricao.toLowerCase().contains("cartao de credito") || descricao.toLowerCase().contains("crédito")) {
            return new com.salao.strategy.PagamentoCartaoCreditoStrategy(1);
        }
        if (descricao.toLowerCase().contains("cartao de debito") || descricao.toLowerCase().contains("débito")) {
            return new com.salao.strategy.PagamentoCartaoDebitoStrategy();
        }
        if (descricao.toLowerCase().contains("pix")) {
            return new com.salao.strategy.PagamentoPixStrategy();
        }
        return new PagamentoDinheiroStrategy();
    }
}
