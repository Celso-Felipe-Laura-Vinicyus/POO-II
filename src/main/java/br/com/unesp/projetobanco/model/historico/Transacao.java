package br.com.unesp.projetobanco.model.historico;

import java.time.LocalDateTime;

public class Transacao {
    private LocalDateTime dataHora;
    private String tipo;
    private double valor;

    public Transacao(String tipo, double valor) {
        this.dataHora = LocalDateTime.now();
        this.tipo = tipo;
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public String exibirDados(){
        String dados = "Data e hora: " + dataHora + "\n";
        dados = dados + "Tipo: " + tipo + "\n";
        dados = dados + "Valor: R$" + valor + "\n";
        return dados;
    }
}
