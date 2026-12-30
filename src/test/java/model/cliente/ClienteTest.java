package br.com.unesp.projetobanco.model.cliente;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import br.com.unesp.projetobanco.model.endereco.Endereco;

public class ClienteTest {

    private Endereco endereco;

    @Before
    public void setUp() {
        endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
    }

    @Test
    public void testClientePFGetNome() {
        ClientePF clientePF = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL", "João Silva", "123.456.789-00");
        assertEquals("João Silva", clientePF.getNome());
    }

    @Test
    public void testClientePFExibirDados() {
        ClientePF clientePF = new ClientePF("4002-8922", "teste@teste.com", endereco, "EMAIL", "João Silva", "123.456.789-00");
        String dados = clientePF.exibirDados();
        assertTrue("Deve conter nome", dados.contains("João Silva"));
        assertTrue("Deve indicar pessoa física", dados.contains("Pessoa física"));
        assertTrue("Deve conter CPF", dados.contains("123.456.789-00"));
        assertTrue("Deve conter telefone", dados.contains("4002-8922"));
        assertTrue("Deve conter email", dados.contains("teste@teste.com"));
        assertTrue("Deve conter endereço", dados.contains("Endereço:"));
    }

    @Test
    public void testClientePJGetNome() {
        ClientePJ clientePJ = new ClientePJ("4002-8922", "teste@teste.com", endereco, "EMAIL", "Empresa XYZ", "12.345.678/0001-99");
        assertEquals("Empresa XYZ", clientePJ.getNome());
    }

    @Test
    public void testClientePJExibirDados() {
        ClientePJ clientePJ = new ClientePJ("4002-8922", "teste@teste.com", endereco, "EMAIL", "Empresa XYZ", "12.345.678/0001-99");
        String dados = clientePJ.exibirDados();
        assertTrue("Deve conter razão social", dados.contains("Razão social: Empresa XYZ"));
        assertTrue("Deve indicar pessoa jurídica", dados.contains("Pessoa jurídica"));
        assertTrue("Deve conter CNPJ", dados.contains("12.345.678/0001-99"));
        assertTrue("Deve conter telefone", dados.contains("4002-8922"));
        assertTrue("Deve conter email", dados.contains("teste@teste.com"));
        assertTrue("Deve conter endereço", dados.contains("Endereço:"));
    }

    @Test
    public void testClienteAbstractCannotBeInstantiated() {
        try {
            new Cliente("4002-8922", "teste@teste.com", endereco, "EMAIL") {
                @Override
                public String getNome() { return "test"; }
                @Override
                public String exibirDados() { return "test"; }
            };
            fail("Não deveria conseguir instanciar classe abstracta Cliente");
        } catch (Exception e) {
            // Expected - classe abstrata
        }
    }
}