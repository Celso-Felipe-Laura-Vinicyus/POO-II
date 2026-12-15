package br.com.unesp.projetobanco.model.operacoes;

import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.emprestimo.Emprestimo;

public class ContratacaoEmprestimo implements Operacao {
    private Conta conta;
    private Emprestimo emprestimo;

    public ContratacaoEmprestimo(Conta conta, Emprestimo emprestimo) {
        this.conta = conta;
        this.emprestimo = emprestimo;
    }

    @Override
    public void executar() {
        // validar dados, depositar valor e armazenar emprestimo na conta
    }

    @Override
    public String notificacao() {
        return "Empréstimo realizado com sucesso! Consulte o saldo da sua conta para verificar o valor disponível.";
    }
}
