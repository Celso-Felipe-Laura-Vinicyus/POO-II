package br.com.unesp.projetobanco.model.operacoes;

public interface Operacao {
    void executar() throws IllegalArgumentException, IllegalStateException;
    String notificacao();
}
