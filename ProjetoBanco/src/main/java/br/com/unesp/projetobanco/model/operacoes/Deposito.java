package br.com.unesp.projetobanco.model.operacoes;
import br.com.unesp.projetobanco.model.conta.Conta;

public class Deposito implements Operacao{
    private Conta conta;
    private Double valor;

    public Deposito(Conta conta, Double valor) {
        this.conta = conta;
        this.valor = valor;
    }
    
    @Override
    public void executar(){
        conta.deposita(valor);
    }
    
    @Override
    public String notificacao(){
        return "Depósito no valor de R$" + valor + " para a conta " + conta.getNumero() + " foi bem sucedido!";
    }
    
}
