package br.com.unesp.projetobanco.model.conta;

import java.util.ArrayList;
import br.com.unesp.projetobanco.model.cliente.Cliente;
import br.com.unesp.projetobanco.model.operacoes.Emprestimo;
import br.com.unesp.projetobanco.model.historico.RegistroLog;

public abstract class Conta {
    protected int numero;
    protected Cliente titular;
    protected double saldo;
    
    private ArrayList<RegistroLog> historico; //para o Log

    //Construtor////////////////////////////////////////////
    public Conta(int numero, Cliente titular) {
        this.numero = numero;
        this.titular = titular;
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

    public ArrayList<RegistroLog> getHistorico() {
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
    
    abstract public String exibirDadosConta();

    public void adicionarTransacao(RegistroLog transacao) {
        historico.add(transacao);
    }
}
