/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.unesp.projetobanco.persistencia;

import br.com.unesp.projetobanco.model.banco.Banco;
import java.io.IOException;

/**
 *
 * @author Celso
 * 
 * FACADE, encapsula e coordena as operações de carregamento e salvamento do sistema inteiro, 
 * (funcionparios, clientes e contas) que ficam nos .cvs de cada um.
 */
public class BancoPersistencia {
    private final ClienteCSV clienteCSV = new ClienteCSV();
    private final ContaCSV contaCSV = new ContaCSV();
    private final FuncionarioCSV funcionarioCSV = new FuncionarioCSV();
    private final HistoricoCSV historicoCSV = new HistoricoCSV();

    /** Limpa o Singleton do Banco e adiciona o que está contidos nos .csvs" e
     * joga uma exception caso ocorra erro na leitura.
     * 
     * @throws IOException 
     */
    public void carregarTudo() throws IOException {
        Banco banco = Banco.getInstance();

        banco.getClientes().clear();
        banco.getContas().clear();
        banco.getFuncionarios().clear();

        banco.getClientes().addAll(clienteCSV.carregar());
        banco.getContas().addAll(contaCSV.carregar(banco.getClientes()));
        historicoCSV.carregar(banco.getContas());
        banco.getFuncionarios().addAll(funcionarioCSV.carregar());
    }

    /** Salvamento de clientes, contas e historico, lança exceção IO caso não consiga./
     * 
     * @throws IOException 
     */
    public void salvarClientesEContas() throws IOException {
        Banco banco = Banco.getInstance();
        clienteCSV.salvar(banco.getClientes());
        contaCSV.salvar(banco.getContas());
        historicoCSV.salvar(banco.getContas());
    }

    /** Mesma coisa do de cima, mas para funcionários agora./
     * 
     * @throws IOException 
     */
    public void salvarFuncionarios() throws IOException {
        Banco banco = Banco.getInstance();
        funcionarioCSV.salvar(banco.getFuncionarios());
    }
}

