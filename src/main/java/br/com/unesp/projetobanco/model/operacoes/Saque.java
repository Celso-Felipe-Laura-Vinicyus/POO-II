package br.com.unesp.projetobanco.model.operacoes;
import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.historico.Log;

public class Saque implements Operacao{
    private Conta conta;
    private Double valor;

    public Saque(Conta conta, Double valor) {
        this.conta = conta;
        this.valor = valor;
    }
    
    @Override
    public void executar(){
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser maior que zero.");
        }
        if (!conta.saca(valor)){
            throw new IllegalStateException("Saque mal sucedido, saldo insuficiente");
        }
    }
    
    @Override
    public String notificacao(){
        return "Saque no valor de R$" + valor + " para a conta " + conta.getNumero() + " foi bem sucedido!";
    }

    @Override
    public void registrarLog(Log log){
        log.registrar(conta, "Saque", valor, null);
    }
    
}
