package br.com.unesp.projetobanco.model.operacoes;
import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.historico.Log;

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

    @Override
    public void registrarLog(Log log){ //gera um registro para a conta de origem e outro para a conta de destino
        log.registrar(conta, "Transferência enviada", valor);
        log.registrar(contaDestino, "Transferência recebida", valor);
    }
    
}
