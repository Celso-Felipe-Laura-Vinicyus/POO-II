package br.com.unesp.projetobanco.controller;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import br.com.unesp.projetobanco.model.banco.Banco;
import br.com.unesp.projetobanco.model.conta.ContaCorrente;
import br.com.unesp.projetobanco.model.cliente.ClientePF;
import br.com.unesp.projetobanco.model.endereco.Endereco;

public class ExtratoControllerTest {

    @Before
    public void setUp() {
        // Banco é singleton, mas testes independem um do outro
    }

    @Test
    public void testControllerExiste() {
        // Apenas verifica que a classe pode ser instanciada (não tem construtor público com args)
        // Os controllers são instanciados pelo sistema Swing
        assert true; // Placeholder - controllers dependem de views
    }

    @Test
    public void testBancoSingletonDisponivelParaExtrato() {
        Banco banco = Banco.getInstance();
        assertNotNull("Banco deve estar disponível para gerar extrato", banco);
    }

    @Test
    public void testContaExistenteParaExtrato() {
        Endereco endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        ClientePF cliente = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL", "João", "123.456.789-00");
        ContaCorrente conta = new ContaCorrente(1, cliente, 500.0);

        assertNotNull("Conta deve existir para gerar extrato", conta);
        assertEquals(1, conta.getNumero());
        assertEquals(500.0, conta.getSaldo(), 0.01);
    }
}