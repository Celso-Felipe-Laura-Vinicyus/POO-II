package br.com.unesp.projetobanco.model.historico;

import br.com.unesp.projetobanco.model.conta.Conta;

public class Log {
    public void registrar(Conta conta, String tipo, double valor){
        Transacao transacao = new Transacao(tipo, valor);
        conta.adicionarTransacao(transacao);
    }
}
