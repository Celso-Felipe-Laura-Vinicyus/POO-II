package br.com.unesp.projetobanco.model.endereco;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class EnderecoTest {

    @Test
    public void testEnderecoExibirCompleto() {
        Endereco endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        String exibido = endereco.exibir();
        assertTrue("Deve conter rua", exibido.contains("Rua: Rua A"));
        assertTrue("Deve conter número", exibido.contains("Número: 100"));
        assertTrue("Deve conter bairro", exibido.contains("Bairro: Centro"));
        assertTrue("Deve conter cidade", exibido.contains("Cidade: São Paulo"));
        assertTrue("Deve conter estado", exibido.contains("Estado: SP"));
        assertTrue("Deve conter CEP", exibido.contains("CEP: 01000-000"));
        assertTrue("Deve conter telefone", exibido.contains("Telefone residencial: 4002-8922"));
    }

    @Test
    public void testEnderecoSemInformacoesOpcionais() {
        Endereco endereco = new Endereco(null, 0, null, null, null, null, null);
        String exibido = endereco.exibir();
        assertTrue("Deve exibir número mesmo com outras nulas", exibido.contains("Número: 0"));
    }

    @Test
    public void testEnderecoGettersESetters() {
        Endereco endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");

        assertEquals("Rua A", endereco.getRua());
        assertEquals(100, endereco.getNumero());
        assertEquals("Centro", endereco.getBairro());
        assertEquals("São Paulo", endereco.getCidade());
        assertEquals("SP", endereco.getEstado());
        assertEquals("01000-000", endereco.getCep());
        assertEquals("4002-8922", endereco.getTelefone());

        endereco.setRua("Rua B");
        assertEquals("Rua B", endereco.getRua());

        endereco.setNumero(200);
        assertEquals(200, endereco.getNumero());

        endereco.setBairro("Jardim");
        assertEquals("Jardim", endereco.getBairro());

        endereco.setCidade("Campinas");
        assertEquals("Campinas", endereco.getCidade());

        endereco.setEstado("RJ");
        assertEquals("RJ", endereco.getEstado());

        endereco.setCep("22041-001");
        assertEquals("22041-001", endereco.getCep());

        endereco.setTelefone("2233-4455");
        assertEquals("2233-4455", endereco.getTelefone());
    }
}