package com.salao.repository;

import com.salao.model.Servico;

import java.util.ArrayList;
import java.util.List;

public class ServicoRepositoryArquivo implements ServicoRepository {

    private static final String NOME_ARQUIVO = "servicos";
    private static final String CABECALHO = "id,nome,preco,duracaoMinutos";

    @Override
    public Servico salvar(Servico servico) {
        List<Servico> servicos = new ArrayList<>(listarTodos());
        servicos.add(servico);

        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (Servico s : servicos) {
            linhas.add(String.join(",",
                    String.valueOf(s.getId()),
                    escapar(s.getNome()),
                    String.valueOf(s.getPreco()),
                    String.valueOf(s.getDuracaoMinutos())
            ));
        }
        ArquivoPersistenciaUtil.salvarLinhas(NOME_ARQUIVO, linhas);
        return servico;
    }

    @Override
    public List<Servico> listarTodos() {
        List<Servico> servicos = new ArrayList<>();
        List<String> linhas = ArquivoPersistenciaUtil.carregarLinhas(NOME_ARQUIVO);

        for (String linha : linhas) {
            if (linha == null || linha.isBlank() || isCabecalho(linha)) {
                continue;
            }
            String[] campos = dividirCsv(linha);
            if (campos.length < 4) {
                continue;
            }
            servicos.add(new Servico(
                    removerAspas(campos[1]),
                    Double.parseDouble(campos[2]),
                    Integer.parseInt(campos[3])
            ));
        }
        return servicos;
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
}
