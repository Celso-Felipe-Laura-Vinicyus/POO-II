/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.unesp.projetobanco.model.operacoes;
import br.com.unesp.projetobanco.model.conta.Conta;

import br.com.unesp.projetobanco.model.historico.Log;

/**
 *
 * @author celso.gn
 */
public class Pix implements Operacao{
    
    private Conta conta; // Posteriormente, será trocado para chave (poderá aceitar CPF/CNPJ, Email e Telefone de um dos clientes)
    private double valor;
    
    public Pix(Conta chave, double valor) {
        this.conta = chave;
        this.valor = valor;
    }
    
    @Override
    public void executar(){
        conta.deposita(valor);
    }
    
    @Override
    public String notificacao(){
        return "Depósito no valor de R$" + valor + " para a chave " + conta.getNumero() + " foi bem sucedido!";
    }

    @Override
    public void registrarLog(Log log) {
        log.registrar(conta, "Pix", valor);
    }
}
