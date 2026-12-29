package br.com.unesp.projetobanco.model.operacoes;

import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.historico.Log;

public class ContratacaoEmprestimo implements Operacao {
    private Conta conta;
    private Emprestimo emprestimo;
    private Double valorParcelas;
    private Double valorTotal;
    private Double valorJuros;

    public ContratacaoEmprestimo(Conta conta, Emprestimo emprestimo) {
        this.conta = conta;
        this.emprestimo = emprestimo;
    }

    @Override
    public void executar() {
        if(conta == null || emprestimo == null) throw new IllegalArgumentException("Dados invalidos!");
        this.valorParcelas = emprestimo.calcularParcela();
        this.valorTotal = emprestimo.calcularValorTotal();
        this.valorJuros = emprestimo.calcularJurosTotal();
        //Credita valor do empréstimo na conta
        conta.deposita(emprestimo.getValor());
    }

    @Override
    public String notificacao() {
        return "Empréstimo no valor de " + 
                emprestimo.getValor() + 
                " realizado com sucesso!\n" + 
                emprestimo.exibirEmprestimo(valorParcelas, valorJuros, valorTotal);
    }

    @Override
    public void registrarLog(Log log){
        String observacao = "\n" +  emprestimo.exibirEmprestimo(valorParcelas, valorJuros, valorTotal);
        log.registrar(conta, "Contratação de empréstimo", emprestimo.getValor(), observacao);
    }
}
