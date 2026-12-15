/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.unesp.projetobanco.model.operacoes;

import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.historico.Log;

/**
 *
 * @author Admin
 */
public class CartaoCredito implements Operacao {
    
    Conta numeroCartao;
    double valor;
    
    public CartaoCredito(Conta numeroCartao, double valor) {
        this.numeroCartao = numeroCartao;
        this.valor = valor;
    }
    
    @Override
    public void executar(){
        numeroCartao.deposita(valor);
    }
    
    @Override
    public String notificacao(){
        return "Pagamento no valor de R$ " + valor + " feito no Cartão de Crédito " + numeroCartao.getNumero();
    }

    @Override
    public void registrarLog(Log log) {
        log.registrar(numeroCartao, "Cartao", valor);
    }
}
