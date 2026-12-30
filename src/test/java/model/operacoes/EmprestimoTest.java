package br.com.unesp.projetobanco.model.operacoes;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class EmprestimoTest {

    private Emprestimo emprestimo;

    @Before
    public void setUp() {
        emprestimo = new Emprestimo(1000.0, 0.05, 12);
    }

    @Test
    public void testCalcularParcelaZeroTaxa() {
        Emprestimo zeroTaxa = new Emprestimo(1000.0, 0.0, 10);
        double parcela = zeroTaxa.calcularParcela();
        assertEquals(100.0, parcela, 0.01);
    }

    @Test
    public void testCalcularParcelComTaxa() {
        double parcela = emprestimo.calcularParcela();
        double expected = (1000 * 0.05) / (1 - Math.pow(1 + 0.05, -12));
        assertEquals(expected, parcela, 0.01);
    }

    @Test
    public void testCalcularValorTotal() {
        double total = emprestimo.calcularValorTotal();
        assertEquals(12 * emprestimo.calcularParcela(), total, 0.01);
    }

    @Test
    public void testCalcularJurosTotal() {
        double juros = emprestimo.calcularJurosTotal();
        assertEquals(total - 1000.0, juros, 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstrutorValorNegativo() {
        new Emprestimo(-100.0, 0.05, 12);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstrutorTaxaNegativa() {
        new Emprestimo(100.0, -0.05, 12);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstrutorParcelasZero() {
        new Emprestimo(100.0, 0.05, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstrutorParcelasNegativas() {
        new Emprestimo(100.0, 0.05, -5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstrutorValorZero() {
        new Emprestimo(0.0, 0.05, 12);
    }
}