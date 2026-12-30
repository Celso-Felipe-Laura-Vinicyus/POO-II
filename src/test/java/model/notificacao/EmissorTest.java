package br.com.unesp.projetobanco.model.notificacao;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import br.com.unesp.projetobanco.model.cliente.ClientePF;
import br.com.unesp.projetobanco.model.endereco.Endereco;

public class EmissorTest {

    private Endereco endereco;
    private ClientePF cliente;

    @Before
    public void setUp() {
        endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        cliente = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL");
    }

    @Test
    public void testEmissorEmailEnviar() {
        br.com.unesp.projetobanco.model.notificacao.EmissorEmail emissor = new br.com.unesp.projetobanco.model.notificacao.EmissorEmail();
        String resultado = emissor.enviar("Mensagem de teste", cliente);
        assertTrue("Deve conter email", resultado.contains("teste@teste.com"));
        assertTrue("Deve conter mensagem", resultado.contains("Mensagem de teste"));
    }

    @Test
    public void testEmissorSMSEnviar() {
        br.com.unesp.projetobanco.model.notificacao.EmissorSMS emissor = new br.com.unesp.projetobanco.model.notificacao.EmissorSMS();
        String resultado = emissor.enviar("Mensagem de teste", cliente);
        assertTrue("Deve conter telefone", resultado.contains("4002-8922"));
        assertTrue("Deve conter mensagem", resultado.contains("Mensagem de teste"));
    }

    @Test
    public void testEmissorWhatsappEnviar() {
        br.com.unesp.projetobanco.model.notificacao.EmissorWhatsapp emissor = new br.com.unesp.projetobanco.model.notificacao.EmissorWhatsapp();
        String resultado = emissor.enviar("Mensagem de teste", cliente);
        assertTrue("Deve conter telefone", resultado.contains("4002-8922"));
        assertTrue("Deve conter mensagem", resultado.contains("Mensagem de teste"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmissorTipoInvalido() {
        br.com.unesp.projetobanco.model.notificacao.EmissorFactory.criar("INVALIDO");
    }
}