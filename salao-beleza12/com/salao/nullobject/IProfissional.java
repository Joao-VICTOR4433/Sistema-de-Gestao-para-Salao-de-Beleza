package com.salao.nullobject;

/**
 * PADRÃO DE PROJETO: NULL OBJECT
 * -------------------------------
 * Abstração comum entre um Profissional real e o ProfissionalNulo,
 * usada como tipo de retorno em buscas. Em vez de o repositório devolver
 * null (obrigando o chamador a fazer verificações defensivas em toda
 * parte), ele devolve um objeto "nulo" seguro que responde às mesmas
 * mensagens sem lançar NullPointerException.
 */
public interface IProfissional {
    int getId();
    String getNome();
    String getEspecialidade();
    boolean isNulo();
}
