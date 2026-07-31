package com.salao.composite;

/**
 * PADRÃO DE PROJETO: COMPOSITE
 * ----------------------------
 * Interface comum entre um serviço individual (folha) e um pacote de
 * serviços (composição). Permite que Agendamento e Pagamento tratem um
 * único serviço ou um combo de serviços (ex.: "Dia da Noiva") da mesma
 * forma, sem precisar diferenciar os dois casos.
 */
public interface ComponenteServico {
    String getNome();
    double getPreco();
    int getDuracaoMinutos();
}
