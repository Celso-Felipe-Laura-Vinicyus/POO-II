package br.com.unesp.projetobanco.model.operacoes;
import br.com.unesp.projetobanco.model.conta.Conta;

public class Transferencia implements Operacao{
    private Conta conta;
    private Conta contaDestino;
    private Double valor;

    public Transferencia(Conta conta, Conta contaDestino, Double valor) {
        this.conta = conta;
        this.contaDestino = contaDestino;
        this.valor = valor;
    }
    
    @Override
    public void executar(){
        if (!conta.transfere(contaDestino, valor)){
            throw new IllegalStateException("Transferência mal sucedida, saldo insuficiente");
        }
    }
    
    @Override
    public String notificacao(){
        return "Transferência no valor de R$" + valor + " da conta " + conta.getNumero() 
                + " para a conta " + contaDestino.getNumero() + "foi bem sucedida!";
    }
    
}
