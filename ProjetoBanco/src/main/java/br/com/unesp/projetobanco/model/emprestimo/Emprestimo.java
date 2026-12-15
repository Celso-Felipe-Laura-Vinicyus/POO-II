package br.com.unesp.projetobanco.model.emprestimo;

public class Emprestimo {
    private double valor;
    private double taxa;
    private int parcelas;

    //Construtor do emprestimo/validação do emprestimo
    public Emprestimo(double valor, double taxa, int parcelas) {

        if(valor <=0) throw new IllegalArgumentException("O valor tem que ser maior que zero");
        if(taxa < 0 ) throw new IllegalArgumentException("A taxa não pode ser negativa");
        if(parcelas <=0) throw new IllegalArgumentException("A quantidade de parcelas tem que ser maior que zero");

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
