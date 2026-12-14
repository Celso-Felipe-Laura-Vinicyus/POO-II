package br.com.unesp.projetobanco.model.operacoes;
import br.com.unesp.projetobanco.model.conta.Conta;

public class Saque implements Operacao{
    private Conta conta;
    private Double valor;

    public Saque(Conta conta, Double valor) {
        this.conta = conta;
        this.valor = valor;
    }
    
    @Override
    public void executar(){
        if (!conta.saca(valor)){
            throw new IllegalStateException("Saque mal sucedido, saldo insuficiente");
        }
    }
    
    @Override
    public String notificacao(){
        return "Saque no valor de R$" + valor + " para a conta " + conta.getNumero() + " foi bem sucedido!";
    }
    
}
