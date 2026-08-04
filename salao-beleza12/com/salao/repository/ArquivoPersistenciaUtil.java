package com.salao.repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public final class ArquivoPersistenciaUtil {

    private static final Path PASTA_DADOS = Paths.get("dados");

    private ArquivoPersistenciaUtil() {
    }

    public static Path getArquivo(String nomeArquivo) {
        try {
            Files.createDirectories(PASTA_DADOS);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível criar a pasta de dados.", e);
        }

        String nome = nomeArquivo.endsWith(".csv") ? nomeArquivo : nomeArquivo + ".csv";
        return PASTA_DADOS.resolve(nome);
    }

    public static void salvarLinhas(String nomeArquivo, List<String> linhas) {
        Path caminho = getArquivo(nomeArquivo);
        try {
            Files.write(
                    caminho,
                    linhas,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE
            );
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao salvar dados em CSV: " + caminho, e);
        }
    }

    public static List<String> carregarLinhas(String nomeArquivo) {
        Path caminho = getArquivo(nomeArquivo);
        if (!Files.exists(caminho)) {
            return new ArrayList<>();
        }

        try {
            return Files.readAllLines(caminho, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}
