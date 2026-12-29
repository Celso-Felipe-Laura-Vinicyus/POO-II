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
    
    private Conta conta;
    private double valor;
    private String numeroCartao;
    private int parcelas;
    private double valorParcela;
    
    public CartaoCredito(Conta conta, double valor, String numero, int parcelas) {
        this.conta = conta;
        this.valor = valor;
        this.numeroCartao = numero;
        this.parcelas = parcelas;
        valorParcela = valor / parcelas;
    }
    
    @Override
    public void executar(){
        if (numeroCartao == null || numeroCartao.isBlank()) {
            throw new IllegalArgumentException("O número do cartão deve ser informado.");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero.");
        }
        if (!conta.saca(valor)) {
            throw new IllegalStateException("Saldo insuficiente para realizar o pagamento no cartão.");
        }
    }
    
    @Override
    public String notificacao(){
        
        return "Pagamento no valor de R$ " + valor + 
                " feito no cartão " + numeroCartao + 
                " em " + parcelas + " vez(es) de R$" + String.format("%.2f", valorParcela);
    }

    @Override
    public void registrarLog(Log log) {
        String observacao = "Cartão de número " + numeroCartao + " em " + parcelas + " vez(es) de R$" + String.format("%.2f", valorParcela);
        log.registrar(conta, "Cartao", valor, observacao);
    }
}
