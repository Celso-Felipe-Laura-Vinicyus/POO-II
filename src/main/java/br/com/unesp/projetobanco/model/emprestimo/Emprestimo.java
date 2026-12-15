package br.com.unesp.projetobanco.model.emprestimo;

public class Emprestimo {
    private double valor;
    private double taxa;
    private int parcelas;

    public Emprestimo(double valor, double taxa, int parcelas) {
        this.valor = valor;
        this.taxa = taxa;
        this.parcelas = parcelas;
    }

    // Getters
    public double getValor() {
        return valor;
    }

    public double getTaxa() {
        return taxa;
    }

    public int getParcelas() {
        return parcelas;
    }

    public double calcularParcela() {
        if (taxa == 0){
            return valor / parcelas;
        }
        else return (valor * taxa) / (1 - Math.pow(1 + taxa, -parcelas));
    }

    public double calcularValorTotal(){
        return calcularParcela() * parcelas;
    }

    public double calcularJurosTotal(){
        return calcularValorTotal() - valor;
    }

}
