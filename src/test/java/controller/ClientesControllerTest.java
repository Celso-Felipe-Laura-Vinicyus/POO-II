package br.com.unesp.projetobanco.controller;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import br.com.unesp.projetobanco.model.banco.Banco;
import br.com.unesp.projetobanco.model.cliente.ClientePF;
import br.com.unesp.projetobanco.model.cliente.ClientePJ;
import br.com.unesp.projetobanco.model.endereco.Endereco;

public class ClientesControllerTest {

    private Banco banco;
    private Endereco enderecoPF;
    private Endereco enderecoPJ;

    @Before
    public void setUp() {
        banco = Banco.getInstance();
        enderecoPF = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        enderecoPJ = new Endereco("Rua B", 200, "Jardim", "Campinas", "SP", "13000-000", "19999-8888");
    }

    @Test
    public void testBancoDisponivel() {
        assertNotNull("Banco deve estar disponível", banco);
    }

    @Test
    public void testClientePFCanBeCreated() {
        ClientePF cliente = new ClientePF("4002-8922", "teste@teste.com", enderecoPF, "EMAIL", "João Silva", "123.456.789-00");
        assertNotNull("Cliente PF não deve ser nulo", cliente);
        assertEquals("João Silva", cliente.getNome());
    }

    @Test
    public void testClientePJCanBeCreated() {
        ClientePJ cliente = new ClientePJ("4002-8922", "teste@teste.com", enderecoPJ, "EMAIL", "Empresa XYZ", "12.345.678/0001-99");
        assertNotNull("Cliente PJ não deve ser nulo", cliente);
        assertEquals("Empresa XYZ", cliente.getNome());
    }

    @Test
    public void testInserirClienteNaBanco() {
        Banco banco = Banco.getInstance();
        Endereco endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        ClientePF cliente = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL", "João", "123.456.789-00");

        // O controller adiciona cliente na lista do banco
        banco.getClientes().add(cliente);

        assertEquals(1, banco.getClientes().size());
        assertTrue("Cliente deve estar na lista do banco", banco.getClientes().contains(cliente));
    }
}