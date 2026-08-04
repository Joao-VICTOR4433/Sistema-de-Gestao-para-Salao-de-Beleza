package com.salao.repository;

import com.salao.model.Produto;

import java.util.ArrayList;
import java.util.List;

public class ProdutoRepositoryArquivo implements ProdutoRepository {

    private static final String NOME_ARQUIVO = "produtos";
    private static final String CABECALHO = "id,nome,quantidadeEstoque,precoUnitario";

    @Override
    public Produto salvar(Produto produto) {
        List<Produto> produtos = new ArrayList<>(listarTodos());
        produtos.add(produto);

        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (Produto p : produtos) {
            linhas.add(String.join(",",
                    String.valueOf(p.getId()),
                    escapar(p.getNome()),
                    String.valueOf(p.getQuantidadeEstoque()),
                    String.valueOf(p.getPrecoUnitario())
            ));
        }
        ArquivoPersistenciaUtil.salvarLinhas(NOME_ARQUIVO, linhas);
        return produto;
    }

    @Override
    public List<Produto> listarTodos() {
        List<Produto> produtos = new ArrayList<>();
        List<String> linhas = ArquivoPersistenciaUtil.carregarLinhas(NOME_ARQUIVO);

        for (String linha : linhas) {
            if (linha == null || linha.isBlank() || isCabecalho(linha)) {
                continue;
            }
            String[] campos = dividirCsv(linha);
            if (campos.length < 4) {
                continue;
            }
            produtos.add(new Produto(
                    removerAspas(campos[1]),
                    Integer.parseInt(campos[2]),
                    Double.parseDouble(campos[3])
            ));
        }
        return produtos;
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
