package com.salao.repository;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class RelatorioFinanceiroRepositoryArquivo implements RelatorioFinanceiroRepository {

    private static final String NOME_ARQUIVO = "relatorio_financeiro";
    private static final String CABECALHO = "valorTotal,atualizadoEm";

    @Override
    public void salvar(double total) {
        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        linhas.add(String.join(",",
                String.valueOf(total),
                java.time.LocalDateTime.now().toString()
        ));
        ArquivoPersistenciaUtil.salvarLinhas(NOME_ARQUIVO, linhas);
    }

    @Override
    public Double buscarUltimoValor() {
        List<String> linhas = ArquivoPersistenciaUtil.carregarLinhas(NOME_ARQUIVO);
        for (int i = linhas.size() - 1; i >= 0; i--) {
            String linha = linhas.get(i);
            if (linha == null || linha.isBlank() || linha.equalsIgnoreCase(CABECALHO)) {
                continue;
            }
            String[] campos = linha.split(",", 2);
            if (campos.length >= 2) {
                try {
                    return Double.parseDouble(campos[0]);
                } catch (NumberFormatException e) {
                    return null;
                }
            }
        }
        return null;
    }
}
