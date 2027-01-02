package br.com.unesp.projetobanco.model.historico;

import br.com.unesp.projetobanco.model.conta.Conta;

public class Log {
    //String observacao é criado nas classes de operação e representa informações úteis para apresentar no extrato,
    //como a chave pix em que o pagamento foi enviado, número do cartão, código de barras, etc.
    public void registrar(Conta conta, String tipo, double valor, String observacao){
        RegistroLog registro = new RegistroLog(tipo, valor, observacao);
        conta.adicionarTransacao(registro);
    }
    
}
