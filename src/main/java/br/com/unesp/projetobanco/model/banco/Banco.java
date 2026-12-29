package br.com.unesp.projetobanco.model.banco;

import br.com.unesp.projetobanco.model.cliente.Cliente;
import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.funcionario.Funcionario;
import java.util.ArrayList;

/**
 *
 * author Vinicyus de S. O. Santos
 */

//Classe Singleton do banco que garante um unico ponto de acesso aos arraylists
public class Banco {
    private static Banco instancia;
    private ArrayList<Cliente> clientes; 
    private ArrayList<Conta> contas;
    private ArrayList<Funcionario> funcionarios;
 
    private Banco(){
        this.clientes = new ArrayList<>();
        this.contas = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
    }
    
    public static Banco getInstance(){
        if (instancia == null){
            instancia = new Banco();
        }
        return instancia;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Conta> getContas() {
        return contas;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }
       
}
