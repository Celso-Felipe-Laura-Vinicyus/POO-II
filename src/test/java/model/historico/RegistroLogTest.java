package br.com.unesp.projetobanco.model.historico;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.cliente.ClientePF;
import br.com.unesp.projetobanco.model.endereco.Endereco;

public class RegistroLogTest {

    private Endereco endereco;
    private Conta conta;
    private br.com.unesp.projetobanco.model.historico.RegistroLog registro;

    @Before
    public void setUp() {
        endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        ClientePF cliente = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL", "João", "123.456.789-00");
        conta = new br.com.unesp.projetobanco.model.conta.ContaCorrente(1, cliente, 500.0);
        registro = new br.com.unesp.projetobanco.model.historico.RegistroLog("Depósito", 200.0, "Teste de depósito");
    }

    @Test
    public void testRegistroLogDataHora() {
        assertNotNull("Data/hora não deve ser nula", registro.getDataHora());
    }

    @Test
    public void testRegistroLogTipo() {
        assertEquals("Depósito", registro.getTipo());
    }

    @Test
    public void testRegistroLogValor() {
        assertEquals(200.0, registro.getValor(), 0.01);
    }

    @Test
    public void testRegistroLogObservacao() {
        assertTrue("Deve conter observação", registro.exibirDados().contains("Observações: Teste de depósito"));
    }

    @Test
    public void testRegistroLogExibirDados() {
        String dados = registro.exibirDados();
        assertTrue("Deve conter data", dados.contains("Data e hora:"));
        assertTrue("Deve conter tipo", dados.contains("Tipo: Depósito"));
        assertTrue("Deve conter valor", dados.contains("Valor: R$200,00"));
    }
}