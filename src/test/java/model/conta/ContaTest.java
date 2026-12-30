package br.com.unesp.projetobanco.model.conta;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import br.com.unesp.projetobanco.model.cliente.ClientePF;
import br.com.unesp.projetobanco.model.endereco.Endereco;

public class ContaTest {

    private Conta conta;
    private ClientePF clientePF;
    private Endereco endereco;

    @Before
    public void setUp() {
        endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        clientePF = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL", "João Silva", "123.456.789-00");
        conta = new ContaCorrente(1, clientePF, 500.0);
    }

    @Test
    public void testDepositoPositivo() {
        conta.deposita(200.0);
        assertEquals(700.0, conta.getSaldo(), 0.01);
    }

    @Test
    public void testDepositoNegativo() {
        conta.deposita(-100.0);
        assertEquals(500.0, conta.getSaldo(), 0.01);
    }

    @Test
    public void testDepositoZero() {
        conta.deposita(0.0);
        assertEquals(500.0, conta.getSaldo(), 0.01);
    }

    @Test
    public void testSaquePositivoSaldoSuficiente() {
        boolean resultado = conta.saca(200.0);
        assertTrue(resultado);
        assertEquals(300.0, conta.getSaldo(), 0.01);
    }

    @Test
    public void testSaqueSaldoInsuficiente() {
        boolean resultado = conta.saca(600.0);
        assertFalse(resultado);
        assertEquals(500.0, conta.getSaldo(), 0.01);
    }

    @Test
    public void testSaqueNegativo() {
        boolean resultado = conta.saque(-50.0);
        assertFalse(resultado);
        assertEquals(500.0, conta.getSaldo(), 0.01);
    }

    @Test
    public void testSaqueZero() {
        boolean resultado = conta.saca(0.0);
        assertFalse(resultado);
        assertEquals(500.0, conta.getSaldo(), 0.01);
    }

    @Test
    public void testTransfereSaldoSuficiente() {
        Conta contaDestino = new ContaPoupanca(2, clientePF);
        boolean resultado = conta.transfere(contaDestino, 200.0);
        assertTrue(resultado);
        assertEquals(300.0, conta.getSaldo(), 0.01);
        assertEquals(200.0, contaDestino.getSaldo(), 0.01);
    }

    @Test
    public void testTransfereSaldoInsuficiente() {
        Conta contaDestino = new ContaPoupanca(2, clientePF);
        boolean resultado = conta.transfere(contaDestino, 600.0);
        assertFalse(resultado);
        assertEquals(500.0, conta.getSaldo(), 0.01);
        assertEquals(0.0, contaDestino.getSaldo(), 0.01);
    }

    @Test
    public void testTransfereValorNegativo() {
        Conta contaDestino = new ContaPoupanca(2, clientePF);
        boolean resultado = conta.transfere(contaDestino, -100.0);
        assertFalse(resultado);
        assertEquals(500.0, conta.getSaldo(), 0.01);
    }

    @Test
    public void testTransfereValorZero() {
        Conta contaDestino = new ContaPoupanca(2, clientePF);
        boolean resultado = conta.transfere(contaDestino, 0.0);
        assertFalse(resultado);
        assertEquals(500.0, conta.getSaldo(), 0.01);
    }

    @Test
    public void testSacaDeContaPoupanca() {
        Endereco endPoup = new Endereco("Rua B", 200, "Jardim", "Campinas", "SP", "13000-000", "4002-8922");
        ClientePF clientePoup = new ClientePF("4002-8922", "poup@teste.com", endPoup, "EMAIL", "Maria", "987.654.321-00");
        ContaPoupanca contaPoup = new ContaPoupanca(3, clientePoup, 100.0);

        boolean resultado = contaPoup.saca(50.0);
        assertTrue(resultado);
        assertEquals(50.0, contaPoup.getSaldo(), 0.01);
    }

    @Test
    public void testDepositoEmContaPoupanca() {
        Endereco endPoup = new Endereco("Rua B", 200, "Jardim", "Campinas", "SP", "13000-000", "4002-8922");
        ClientePF clientePoup = new ClientePF("4002-8922", "poup@teste.com", endPoup, "EMAIL", "Maria", "987.654.321-00");
        ContaPoupanca contaPoup = new ContaPoupanca(3, clientePoup, 100.0);

        contaPoup.deposita(300.0);
        assertEquals(400.0, contaPoup.getSaldo(), 0.01);
    }
}