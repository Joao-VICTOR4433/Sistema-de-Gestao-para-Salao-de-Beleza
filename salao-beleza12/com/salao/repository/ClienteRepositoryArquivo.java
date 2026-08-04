package com.salao.repository;

import com.salao.model.Cliente;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteRepositoryArquivo implements ClienteRepository {

    private static final String NOME_ARQUIVO = "clientes";
    private static final String CABECALHO = "id,nome,telefone,email";

    @Override
    public Cliente salvar(Cliente cliente) {
        List<Cliente> clientes = new ArrayList<>(listarTodos());
        clientes.add(cliente);

        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (Cliente c : clientes) {
            linhas.add(String.join(",",
                    String.valueOf(c.getId()),
                    escapar(c.getNome()),
                    escapar(c.getTelefone()),
                    escapar(c.getEmail())
            ));
        }
        ArquivoPersistenciaUtil.salvarLinhas(NOME_ARQUIVO, linhas);
        return cliente;
    }

    @Override
    public Optional<Cliente> buscarPorId(int id) {
        return listarTodos().stream().filter(c -> c.getId() == id).findFirst();
    }

    @Override
    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        List<String> linhas = ArquivoPersistenciaUtil.carregarLinhas(NOME_ARQUIVO);

        for (String linha : linhas) {
            if (linha == null || linha.isBlank() || isCabecalho(linha)) {
                continue;
            }
            String[] campos = dividirCsv(linha);
            if (campos.length < 4) {
                continue;
            }
            clientes.add(new Cliente(
                    removerAspas(campos[1]),
                    removerAspas(campos[2]),
                    removerAspas(campos[3])
            ));
        }
        return clientes;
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
