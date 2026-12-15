package br.com.unesp.projetobanco.model.operacoes;

import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.emprestimo.Emprestimo;
import br.com.unesp.projetobanco.model.historico.Log;


public class SimulacaoEmprestimo implements Operacao {
    private Conta conta;
    private Emprestimo emprestimo;

    public SimulacaoEmprestimo(Conta conta, Emprestimo emprestimo) {
        this.conta = conta;
        this.emprestimo = emprestimo;
    }

    @Override
    public void executar() {

        if(conta == null || emprestimo == null) throw new IllegalArgumentException("Dados invalidos!");

        emprestimo.calcularParcela();
        emprestimo.calcularValorTotal();
        emprestimo.calcularJurosTotal();
        
    }

    @Override
    public String notificacao(){
        return null; //não retorna uma notificacao pois nao altera o saldo da conta
    }

    @Override
    public void registrarLog(Log log){
        log.registrar(conta, "Simulação de empréstimo",
                emprestimo.getValor());
    }
}
