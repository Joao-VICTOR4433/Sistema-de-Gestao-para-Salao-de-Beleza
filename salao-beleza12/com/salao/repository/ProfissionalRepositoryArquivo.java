package com.salao.repository;

import com.salao.model.Profissional;
import com.salao.nullobject.IProfissional;
import com.salao.nullobject.ProfissionalNulo;

import java.util.ArrayList;
import java.util.List;

public class ProfissionalRepositoryArquivo implements ProfissionalRepository {

    private static final String NOME_ARQUIVO = "profissionais";
    private static final String CABECALHO = "id,nome,especialidade";

    @Override
    public Profissional salvar(Profissional profissional) {
        List<Profissional> profissionais = new ArrayList<>(listarTodos());
        profissionais.add(profissional);

        List<String> linhas = new ArrayList<>();
        linhas.add(CABECALHO);
        for (Profissional p : profissionais) {
            linhas.add(String.join(",",
                    String.valueOf(p.getId()),
                    escapar(p.getNome()),
                    escapar(p.getEspecialidade())
            ));
        }
        ArquivoPersistenciaUtil.salvarLinhas(NOME_ARQUIVO, linhas);
        return profissional;
    }

    @Override
    public IProfissional buscarPorId(int id) {
        return listarTodos().stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .map(p -> (IProfissional) p)
                .orElse(ProfissionalNulo.INSTANCIA);
    }

    @Override
    public List<Profissional> listarTodos() {
        List<Profissional> profissionais = new ArrayList<>();
        List<String> linhas = ArquivoPersistenciaUtil.carregarLinhas(NOME_ARQUIVO);

        for (String linha : linhas) {
            if (linha == null || linha.isBlank() || isCabecalho(linha)) {
                continue;
            }
            String[] campos = dividirCsv(linha);
            if (campos.length < 3) {
                continue;
            }
            profissionais.add(new Profissional(
                    removerAspas(campos[1]),
                    removerAspas(campos[2])
            ));
        }
        return profissionais;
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
