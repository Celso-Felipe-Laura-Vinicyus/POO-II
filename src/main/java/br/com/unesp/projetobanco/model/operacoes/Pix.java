package br.com.unesp.projetobanco.model.operacoes;
import br.com.unesp.projetobanco.model.conta.Conta;

import br.com.unesp.projetobanco.model.historico.Log;

/**
 *
 * @author celso.gn
 */
public class Pix implements Operacao{
    
    private Conta conta;
    private double valor;
    private String chave;
    
    public Pix(Conta conta, double valor, String chave) {
        this.conta = conta;
        this.valor = valor;
        this.chave = chave;
    }
    
    @Override
    public void executar(){
        if (chave == null || chave.isBlank()) {
            throw new IllegalArgumentException("A chave pix deve ser informada.");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do pix deve ser maior que zero.");
        }
        if (!conta.saca(valor)){
            throw new IllegalStateException("Pagamento mal sucedido, saldo insuficiente");
        }
    }
    
    @Override
    public String notificacao(){
        return "Pix no valor de R$" + valor + " foi enviado para a chave " + chave;
    }

    @Override
    public void registrarLog(Log log) {
        String observacao = "Enviado para a chave " + chave;
        log.registrar(conta, "Pix", valor, observacao);
    }
}
