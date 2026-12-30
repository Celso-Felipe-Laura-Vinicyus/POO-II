package br.com.unesp.projetobanco.model.funcionario;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class DadosFuncionarioTest {

    @Before
    public void setUp() {
    }

    @Test
    public void testDadosFuncionarioGetterSetterNome() {
        DadosFuncionario dados = new DadosFuncionario();
        dados.setNome("João Silva");
        assertEquals("João Silva", dados.getNome());
    }

    @Test
    public void testDadosFuncionarioGetterSetterCpf() {
        DadosFuncionario dados = new DadosFuncionario();
        dados.setCpf("123.456.789-00");
        assertEquals("123.456.789-00", dados.getCpf());
    }

    @Test
    public void testDadosFuncionarioGetterSetterSalario() {
        DadosFuncionario dados = new DadosFuncionario();
        dados.setSalario(3000.0);
        assertEquals(3000.0, dados.getSalario(), 0.01);
    }

    @Test
    public void testDadosFuncionarioGetterSetterEndereco() {
        Endereco endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        DadosFuncionario dados = new DadosFuncionario();
        dados.setEndereco(endereco);
        assertEquals(endereco, dados.getEndereco());
    }

    @Test
    public void testDadosFuncionarioGetterSetterBonus() {
        DadosFuncionario dados = new DadosFuncionario();
        dados.setBonus(500.0);
        assertEquals(500.0, dados.getBonus(), 0.01);
    }

    @Test
    public void testDadosFuncionarioGetterSetterSetor() {
        DadosFuncionario dados = new DadosFuncionario();
        dados.setSetor("Atendimento");
        assertEquals("Atendimento", dados.getSetor());
    }

    @Test
    public void testDadosFuncionarioGetterSetterArea() {
        DadosFuncionario dados = new DadosFuncionario();
        dados.setArea("Gerência");
        assertEquals("Gerência", dados.getArea());
    }

    @Test
    public void testDadosFuncionarioTodosAtributos() {
        Endereco endereco = new Endereco("Rua A", 100, "Centro", "São Paulo", "SP", "01000-000", "4002-8922");
        DadosFuncionario dados = new DadosFuncionario();
        dados.setNome("Maria");
        dados.setCpf("987.654.321-00");
        dados.setSalario(4000.0);
        dados.setEndereco(endereco);
        dados.setBonus(750.0);
        dados.setSetor("Vendas");
        dados.setArea("Operações");

        assertEquals("Maria", dados.getNome());
        assertEquals("987.654.321-00", dados.getCpf());
        assertEquals(4000.0, dados.getSalario(), 0.01);
        assertEquals(endereco, dados.getEndereco());
        assertEquals(750.0, dados.getBonus(), 0.01);
        assertEquals("Atendimento", dados.getSetor());
        assertEquals("Operações", dados.getArea());
    }
}