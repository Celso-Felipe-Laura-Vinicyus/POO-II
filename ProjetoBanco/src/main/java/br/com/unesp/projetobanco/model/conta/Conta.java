package br.com.unesp.projetobanco.model.conta;

import java.util.ArrayList;
import br.com.unesp.projetobanco.model.cliente.Cliente;
import br.com.unesp.projetobanco.model.emprestimo.Emprestimo;
import br.com.unesp.projetobanco.model.historico.Transacao;

public abstract class Conta {
    protected int numero;
    protected Cliente titular;
    protected double saldo;

    private ArrayList <Emprestimo> emprestimos;
    private ArrayList<Transacao> historico; //para o Log

    //Construtor////////////////////////////////////////////
    public Conta(int numero, Cliente titular) {
        this.numero = numero;
        this.titular = titular;
        this.emprestimos = new ArrayList<>();
        this.historico = new ArrayList<>();
    }
    ////////////////////////////////////////////////////////


    //Setters and Getters///////////////////////////////////
    public int getNumero() {
        return numero;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public ArrayList<Transacao> getHistorico() {
        return historico;
    }

    ////////////////////////////////////////////////////////


    public boolean saca(double valor){
        if (this.saldo < valor){
            return false;
        }else{
            this.saldo -= valor;
            return true;
        }
    }

    public void deposita(double quantidade){
        this.saldo += quantidade;
    }

    public boolean transfere(Conta contaDestino, double valor){
        if (this.saca(valor)){
            contaDestino.deposita(valor);
            return true;
        }
        return false;
    }

    public void atualizaSaldo(double taxa){
        this.saldo += this.saldo * taxa;
    }
    
    abstract public String exibirDadosConta();

    public void adicionarEmprestimo(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    public void adicionarTransacao(Transacao transacao) {
        historico.add(transacao);
    }
}
