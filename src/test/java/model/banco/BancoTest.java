package br.com.unesp.projetobanco.model.banco;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import br.com.unesp.projetobanco.model.cliente.ClientePF;
import br.com.unesp.projetobanco.model.conta.ContaCorrente;
import br.com.unesp.projetobanco.model.endereco.Endereco;

public class BancoTest {

    @Before
    public void setUp() {
        // Cada teste usa o singleton, mas não afeta outros testes diretamente
    }

    @Test
    public void testBancoSingleton() {
        br.com.unesp.projetobanco.model.banco.Banco banco1 = br.com.unesp.projetobanco.model.banco.Banco.getInstance();
        br.com.unesp.projetobanco.model.banco.Banco banco2 = br.com.unesp.projetobanco.model.banco.Banco.getInstance();

        assertSame("Banco deve ser singleton", banco1, banco2);
    }

    @Test
    public void testBancoGerenciarContas() {
        br.com.unesp.projetobanco.model.banco.Banco banco = br.com.unesp.projetobanco.model.banco.Banco.getInstance();

        Endereco endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        ClientePF cliente = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL", "João", "123.456.789-00");
        ContaCorrente conta = new ContaCorrente(1, cliente, 500.0);

        banco.getContas().add(conta);

        assertEquals(1, banco.getContas().size());
        assertTrue("Conta deve estar na lista", banco.getContas().contains(conta));
    }

    @Test
    public void testBancoGerenciarClientes() {
        br.com.unesp.projetobanco.model.banco.Banco banco = br.com.unesp.projetobanco.model.banco.Banco.getInstance();

        Endereco endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        ClientePF cliente = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL", "João", "123.456.789-00");

        banco.getClientes().add(cliente);

        assertEquals(1, banco.getClientes().size());
        assertTrue("Cliente deve estar na lista", banco.getClientes().contains(cliente));
    }
}