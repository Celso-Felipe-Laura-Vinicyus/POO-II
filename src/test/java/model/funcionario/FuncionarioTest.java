package br.com.unesp.projetobanco.model.funcionario;

import br.com.unesp.projetobanco.model.funcionario.Funcionario;
import br.com.unesp.projetobanco.model.funcionario.Gerente;
import br.com.unesp.projetobanco.model.funcionario.Diretor;
import br.com.unesp.projetobanco.model.funcionario.TecnicoBancario;
import br.com.unesp.projetobanco.model.funcionario.DadosFuncionario;
import br.com.unesp.projetobanco.model.Endereco;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class FuncionarioTest {

    private DadosFuncionario dados;
    private Endereco endereco;

    // Prepara os dados utilizados pelos funcionários
    @Before
    public void setUp() {
        endereco = new Endereco(
                "Rua A", 100, "Centro",
                "Frutal", "MG", "38200-000", "34999999999"
        );

        dados = new DadosFuncionario();
        dados.setNome("Carlos");
        dados.setCpf("12345678900");
        dados.setSalario(3000.0);
        dados.setEndereco(endereco);
        dados.setAgencia("001");
        dados.setBonus(500.0);
        dados.setSetor("Financeiro");
        dados.setHorasExtras(10);
        dados.setArea("Administrativo");
    }

    // Verifica a criação de um funcionário comum
    @Test
    public void testFuncionario() {
        Funcionario funcionario = new Funcionario(dados);

        assertEquals("Carlos", funcionario.getNome());
        assertEquals("12345678900", funcionario.getCpf());
        assertEquals(3000.0, funcionario.getSalario(), 0.01);
    }

    // Verifica o acréscimo de 20% no salário do gerente
    @Test
    public void testGerente() {
        Gerente gerente = new Gerente(dados);

        assertEquals("Carlos", gerente.getNome());
        assertEquals(3600.0, gerente.getSalario(), 0.01);
    }

    // Verifica o acréscimo de 35% no salário do diretor
    @Test
    public void testDiretor() {
        Diretor diretor = new Diretor(dados);

        assertEquals("Carlos", diretor.getNome());
        assertEquals(4050.0, diretor.getSalario(), 0.01);
        assertEquals(0.35, diretor.getParteNosLucros(), 0.01);
    }

    // Verifica o cálculo das horas extras do técnico bancário
    @Test
    public void testTecnicoBancario() {
        TecnicoBancario tecnico = new TecnicoBancario(dados);

        assertEquals("Carlos", tecnico.getNome());
        assertEquals(3300.0, tecnico.getSalario(), 0.01);
    }

    // Verifica os atributos de um gerente
    @Test
    public void testGerenteGetterSetter() {
        Gerente gerente = new Gerente(dados);

        gerente.setBonus(700.0);
        gerente.setSetor("Atendimento");

        assertEquals(700.0, gerente.getBonus(), 0.01);
        assertEquals("Atendimento", gerente.getSetor());
        assertEquals(3600.0, gerente.getSalario(), 0.01);
    }

    // Verifica os atributos de um diretor
    @Test
    public void testDiretorGetterSetter() {
        Diretor diretor = new Diretor(dados);

        diretor.setParteNosLucros(0.50);
        diretor.setArea("Gestao");

        assertEquals(0.50, diretor.getParteNosLucros(), 0.01);
        assertEquals("Gestao", diretor.getArea());
        assertEquals(4050.0, diretor.getSalario(), 0.01);
    }

    // Verifica os atributos de um técnico bancário
    @Test
    public void testTecnicoBancarioGetterSetter() {
        TecnicoBancario tecnico = new TecnicoBancario(dados);

        tecnico.setHorasExtras(15);
        tecnico.setBonus(400.0);

        assertEquals(15, tecnico.getHorasExtras());
        assertEquals(400.0, tecnico.getBonus(), 0.01);
        assertEquals(3300.0, tecnico.getSalario(), 0.01);
    }
}