/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.unesp.projetobanco.model.operacoes;


import br.com.unesp.projetobanco.model.historico.Log;
import br.com.unesp.projetobanco.model.conta.Conta;

/**
 *
 * @author celso.gn
 */
public class Boleto implements Operacao{
    
    private Conta conta;
    private double valor;
    private String codigoBarras;
    
    public Boleto(Conta conta, double valor, String codigoBarras) {
        this.conta = conta;
        this.valor = valor;
        this.codigoBarras = codigoBarras;
    }
    
    @Override
    public void executar(){
        if (codigoBarras == null || codigoBarras.isBlank()) {
            throw new IllegalArgumentException("O código de barras deve ser informado.");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor da compra deve ser maior que zero.");
        }
        if (!conta.saca(valor)) {
            throw new IllegalStateException("Saldo insuficiente para realizar o pagamento no boleto.");
        }
    }
    
    @Override
    public String notificacao(){
        return "Boleto pago no valor de R$" + valor + " no código de baras " + codigoBarras;
    }

    @Override
    public void registrarLog(Log log) {
        String observacao = "Realizado no boleto de código " + codigoBarras;
        log.registrar(conta, "Boleto", valor, observacao);
    }
}
