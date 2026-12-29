package br.com.unesp.projetobanco.model.operacoes;
import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.historico.Log;

public class Deposito implements Operacao{
    private Conta conta;
    private Double valor;

    public Deposito(Conta conta, Double valor) {
        this.conta = conta;
        this.valor = valor;
    }
    
    @Override
    public void executar(){
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do depósito deve ser maior que zero.");
        }
        conta.deposita(valor);
    }
    
    @Override
    public String notificacao(){
        return "Depósito no valor de R$" + valor + " para a conta " + conta.getNumero() + " foi bem sucedido!";
    }

    @Override
    public void registrarLog(Log log) {
        log.registrar(conta, "Depósito", valor, null);
    }
}
