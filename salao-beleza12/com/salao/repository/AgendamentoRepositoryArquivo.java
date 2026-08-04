package com.salao.repository;

import com.salao.model.Agendamento;
import com.salao.model.Cliente;
import com.salao.model.Profissional;
import com.salao.model.Servico;
import com.salao.model.StatusAgendamento;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AgendamentoRepositoryArquivo implements AgendamentoRepository {

    private static final String NOME_ARQUIVO = "agendamentos";
    private static final String CABECALHO = "id,clienteId,clienteNome,profissionalId,profissionalNome,servicoNome,servicoPreco,servicoDuracao,dataHora,status";
    private static int proximoIdGlobal = 1;

    @Override
    public Agendamento salvar(Agendamento agendamento) {
        List<Agendamento> agendamentos = new ArrayList<>(listarTodos());
        agendamentos.add(agendamento);

        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (Agendamento a : agendamentos) {
            linhas.add(String.join(",",
                    String.valueOf(a.getId()),
                    String.valueOf(a.getCliente().getId()),
                    escapar(a.getCliente().getNome()),
                    String.valueOf(a.getProfissional().getId()),
                    escapar(a.getProfissional().getNome()),
                    escapar(a.getServico().getNome()),
                    String.valueOf(a.getServico().getPreco()),
                    String.valueOf(a.getServico().getDuracaoMinutos()),
                    escapar(a.getDataHora().toString()),
                    String.valueOf(a.getStatus())
            ));
        }
        ArquivoPersistenciaUtil.salvarLinhas(NOME_ARQUIVO, linhas);
        return agendamento;
    }

    @Override
    public List<Agendamento> listarTodos() {
        List<Agendamento> agendamentos = new ArrayList<>();
        List<String> linhas = ArquivoPersistenciaUtil.carregarLinhas(NOME_ARQUIVO);

        for (String linha : linhas) {
            if (linha == null || linha.isBlank() || isCabecalho(linha)) {
                continue;
            }
            String[] campos = dividirCsv(linha);
            if (campos.length < 8) {
                continue;
            }

            Cliente cliente = new Cliente(removerAspas(campos[2]), "", "");
            Profissional profissional = new Profissional(removerAspas(campos[4]), "");

            Servico servico;
            Agendamento agendamento;
            if (campos.length >= 10) {
                servico = new com.salao.model.Servico(
                        removerAspas(campos[5]),
                        Double.parseDouble(campos[6]),
                        Integer.parseInt(campos[7])
                );
                agendamento = new Agendamento(
                        Integer.parseInt(campos[0]),
                        cliente,
                        profissional,
                        servico,
                        LocalDateTime.parse(removerAspas(campos[8]))
                );
                agendamento.setStatus(StatusAgendamento.valueOf(campos[9]));
            } else {
                double precoServico = buscarPrecoServicoPorNome(removerAspas(campos[5]));
                servico = new com.salao.model.Servico(removerAspas(campos[5]), precoServico, 0);
                agendamento = new Agendamento(
                        Integer.parseInt(campos[0]),
                        cliente,
                        profissional,
                        servico,
                        LocalDateTime.parse(removerAspas(campos[6]))
                );
                agendamento.setStatus(StatusAgendamento.valueOf(campos[7]));
            }
            agendamentos.add(agendamento);
        }
        return agendamentos;
    }

    @Override
    public List<Agendamento> listarPorCliente(Cliente cliente) {
        return listarTodos().stream().filter(a -> a.getCliente().equals(cliente)).toList();
    }

    @Override
    public List<Agendamento> listarAtivosPorProfissional(Profissional profissional) {
        return listarTodos().stream()
                .filter(a -> a.getProfissional().equals(profissional) && a.getStatus() != StatusAgendamento.CANCELADO)
                .toList();
    }

    @Override
    public Map<StatusAgendamento, Long> contarPorStatus() {
        Map<StatusAgendamento, Long> mapa = new LinkedHashMap<>();
        for (StatusAgendamento status : StatusAgendamento.values()) {
            long total = listarTodos().stream().filter(a -> a.getStatus() == status).count();
            mapa.put(status, total);
        }
        return mapa;
    }

    @Override
    public int proximoId() {
        return proximoIdGlobal++;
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

    private static double buscarPrecoServicoPorNome(String nomeServico) {
        if (nomeServico == null || nomeServico.isBlank()) {
            return 0.0;
        }
        List<String> linhas = ArquivoPersistenciaUtil.carregarLinhas("servicos");
        for (String linha : linhas) {
            if (linha == null || linha.isBlank() || linha.startsWith("id,")) {
                continue;
            }
            String[] campos = dividirCsv(linha);
            if (campos.length >= 4 && removerAspas(campos[1]).equalsIgnoreCase(nomeServico)) {
                return Double.parseDouble(campos[2]);
            }
        }
        return 0.0;
    }
}
