package br.com.unesp.projetobanco.model.operacoes;

import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.emprestimo.Emprestimo;
import br.com.unesp.projetobanco.model.historico.Log;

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

    @Override
    public void registrarLog(Log log){
        log.registrar(conta, "Contratação de empréstimo",
                emprestimo.getValor());
    }
}
