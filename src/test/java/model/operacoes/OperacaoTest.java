package br.com.unesp.projetobanco.model.operacoes;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.conta.ContaCorrente;
import br.com.unesp.projetobanco.model.cliente.ClientePF;
import br.com.unesp.projetobanco.model.endereco.Endereco;

public class OperacaoTest {

    private Conta conta;
    private Endereco endereco;
    private ClientePF cliente;

    @Before
    public void setUp() {
        endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        cliente = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL");
        conta = new ContaCorrente(1, cliente, 500.0);
    }

    @Test
    public void testDepositoOperacaoExecutar() {
        br.com.unesp.projetobanco.model.operacoes.Deposito deposito = new br.com.unesp.projetobanco.model.operacoes.Deposito(conta, 200.0);
        deposito.executar();
        assertEquals(700.0, conta.getSaldo(), 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDepositoValorNegativoExcecao() {
        br.com.unesp.projetobanco.model.operacoes.Deposito deposito = new br.com.unesp.projetobanco.model.operacoes.Deposito(conta, -100.0);
        deposito.executar();
    }

    @Test
    public void testSaqueOperacaoExecutarSaldoSuficiente() {
        br.com.unesp.projetobanco.model.operacoes.Saque saque = new br.com.unesp.projetobanco.model.operacoes.Saque(conta, 200.0);
        saque.executar();
        assertEquals(300.0, conta.getSaldo(), 0.01);
    }

    @Test(expected = IllegalStateException.class)
    public void testSaqueOperacaoSaldoInsuficienteExcecao() {
        br.com.unesp.projetobanco.model.operacoes.Saque saque = new br.com.unesp.projetobanco.model.operacoes.Saque(conta, 600.0);
        saque.executar();
    }

    @Test
    public void testTransferenciaOperacaoExecutar() {
        Conta contaDestino = new ContaCorrente(2, cliente, 0.0);
        br.com.unesp.projetobanco.model.operacoes.Transferencia transferencia = new br.com.unesp.projetobanco.model.operacoes.Transferencia(conta, contaDestino, 200.0);
        transferencia.executar();
        assertEquals(300.0, conta.getSaldo(), 0.01);
        assertEquals(200.0, contaDestino.getSaldo(), 0.01);
    }

    @Test(expected = IllegalStateException.class)
    public void testTransferenciaOperacaoSaldoInsuficienteExcecao() {
        Conta contaDestino = new ContaCorrente(2, cliente, 0.0);
        br.com.unesp.projetobanco.model.operacoes.Transferencia transferencia = new br.com.unesp.projetobanco.model.operacoes.Transferencia(conta, contaDestino, 600.0);
        transferencia.executar();
    }

    @Test
    public void testCartaoCreditoOperacaoExecutar() {
        br.com.unesp.projetobanco.model.operacoes.CartaoCredito cartao = new br.com.unesp.projetobanco.model.operacoes.CartaoCredito(conta, 100.0, "1234567812345678", 1);
        cartao.executar();
        assertEquals(400.0, conta.getSaldo(), 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCartaoCreditoSemNumeroExcecao() {
        br.com.unesp.projetobanco.model.operacoes.CartaoCredito cartao = new br.com.unesp.projetobanco.model.operacoes.CartaoCredito(conta, 100.0, null, 1);
        cartao.executar();
    }

    @Test(expected = IllegalStateException.class)
    public void testCartaoCreditoSaldoInsuficienteExcecao() {
        br.com.unesp.projetobanco.model.operacoes.CartaoCredito cartao = new br.com.unesp.projetobanco.model.operacoes.CartaoCredito(conta, 600.0, "1234567812345678", 1);
        cartao.executar();
    }

    @Test
    public void testPixOperacaoExecutar() {
        br.com.unesp.projetobanco.model.operacoes.Pix pix = new br.com.unesp.projetobanco.model.operacoes.Pix(conta, 150.0, "chave@teste.com");
        pix.executar();
        assertEquals(350.0, conta.getSaldo(), 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPixSemChaveExcecao() {
        br.com.unesp.projetobanco.model.operacoes.Pix pix = new br.com.unesp.projetobanco.model.operacoes.Pix(conta, 100.0, null);
        pix.executar();
    }

    @Test(expected = IllegalStateException.class)
    public void testPixSaldoInsuficienteExcecao() {
        br.com.unesp.projetobanco.model.operacoes.Pix pix = new br.com.unesp.projetobanco.model.operacoes.Pix(conta, 600.0, "chave@teste.com");
        pix.executar();
    }

    @Test
    public void testBoletoOperacaoExecutar() {
        br.com.unesp.projetobanco.model.operacoes.Boleto boleto = new br.com.unesp.projetobanco.model.operacoes.Boleto(conta, 250.0, "1234567890123");
        boleto.executar();
        assertEquals(250.0, conta.getSaldo(), 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBoletoSemCodigoExcecao() {
        br.com.unesp.projetobanco.model.operacoes.Boleto boleto = new br.com.unesp.projetobanco.model.operacoes.Boleto(conta, 100.0, null);
        boleto.executar();
    }

    @Test(expected = IllegalStateException.class)
    public void testBoletoSaldoInsuficienteExcecao() {
        br.com.unesp.projetobanco.model.operacoes.Boleto boleto = new br.com.unesp.projetobanco.model.operacoes.Boleto(conta, 600.0, "1234567890123");
        boleto.executar();
    }
}