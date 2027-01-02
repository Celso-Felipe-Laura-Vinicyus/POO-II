package br.com.unesp.projetobanco.model.historico;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class RegistroLog {
    private LocalDateTime dataHora;
    private String tipo;
    private double valor;
    private String observacao;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"); //Para exibir as datas


    public RegistroLog(String tipo, double valor, String observacao) {
        this.dataHora = LocalDateTime.now();
        this.tipo = tipo;
        this.valor = valor;
        this.observacao = observacao;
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
    
    public String getObservacao() {
        return observacao;
    }

    public String exibirDados(){
        String dados = "Data e hora: " + dataHora.format(formatter) + "\n";
        dados = dados + "Tipo: " + tipo + "\n";
        dados = dados + "Valor: R$" + valor + "\n";
        if (observacao != null){
            dados = dados + "Observações: " + observacao + "\n";
        }
        return dados;
    }
}
