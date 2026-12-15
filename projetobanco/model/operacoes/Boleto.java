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
    
    Conta codigoBarras;
    double valor;
    
    public Boleto(Conta codigoBarras, double valor) {
        this.codigoBarras = codigoBarras;
        this.valor = valor;
    }
    
    @Override
    public void executar(){
        codigoBarras.deposita(valor);
    }
    
    @Override
    public String notificacao(){
        return "Boleto pago no valor de R$" + valor + " no código de baras " + codigoBarras.getNumero();
    }

    @Override
    public void registrarLog(Log log) {
        log.registrar(codigoBarras, "Boleto", valor);
    }
}
