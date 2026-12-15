package br.com.unesp.projetobanco.model.operacoes;

import br.com.unesp.projetobanco.model.historico.Log;

public interface Operacao {
    void executar() throws IllegalArgumentException, IllegalStateException;
    String notificacao();
    void registrarLog(Log log);
}
