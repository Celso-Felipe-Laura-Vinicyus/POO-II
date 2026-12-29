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
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor da tranferência deve ser maior que zero.");
        }
        if (!conta.transfere(contaDestino, valor)){
            throw new IllegalStateException("Transferência mal sucedida, saldo insuficiente");
        }
    }
    
    @Override
    public String notificacao(){
        return "Transferência bem sucedida!\nValor: R$" + valor + 
                "\nConta de origem: Conta n. " + conta.getNumero() + ", de " + conta.getTitular().getNome() + 
                "\nConta de destino: Conta n. " + contaDestino.getNumero() + ", de " + conta.getTitular().getNome();
    }

    @Override
    public void registrarLog(Log log){ //gera um registro para a conta de origem e outro para a conta de destino
        String observacaoOrigem = "Enviada para a conta n. " + contaDestino.getNumero() + 
                ", de " + conta.getTitular().getNome();
        String observacaoDestino = "Enviada pela conta n. " + contaDestino.getNumero() + 
                ", de " + conta.getTitular().getNome();
        log.registrar(conta, "Transferência enviada", valor, observacaoOrigem);
        log.registrar(contaDestino, "Transferência recebida", valor, observacaoDestino);
    }
    
}
