/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.unesp.projetobanco.persistencia;

import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.historico.RegistroLog;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 *
 * @author Celso
 * 
 * A classe "HistoricoCSV" funciona da mesma maneira que "ClienteCSV", porém para o histórico de operações do sistema.
 */
public class HistoricoCSV {
    private final String caminhoArquivo;

    public HistoricoCSV() {
        this("data/historico.csv");
    }

    public HistoricoCSV(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public void salvar(List<Conta> contas) throws IOException {
        File arquivo = new File(caminhoArquivo);
        if (arquivo.getParentFile() != null) {
            arquivo.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8))) {

            writer.write("NUMERO_CONTA;DATA_HORA;TIPO;VALOR;OBSERVACAO");
            writer.newLine();

            for (Conta conta : contas) {
                for (RegistroLog log : conta.getHistorico()) {
                    writer.write(converterParaLinha(conta.getNumero(), log));
                    writer.newLine();
                }
            }
        }
    }

    public void carregar(List<Conta> contasCarregadas) throws IOException {
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) {
            return;
        }

        Map<Integer, Conta> mapaContas = new HashMap<>();
        for (Conta c : contasCarregadas) {
            mapaContas.put(c.getNumero(), c);
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {

            reader.readLine(); // Pula o cabeçalho
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }
                String[] d = linha.split(";", -1);
                int numeroConta = Integer.parseInt(d[0]);
                LocalDateTime dataHora = LocalDateTime.parse(d[1]);
                String tipo = d[2];
                double valor = Double.parseDouble(d[3]);
                String observacao = d[4].isEmpty() ? null : d[4];

                Conta conta = mapaContas.get(numeroConta);
                if (conta != null) {
                    conta.adicionarTransacao(new RegistroLog(tipo, valor, observacao));
                }
            }
        }
    }

    private String converterParaLinha(int numeroConta, RegistroLog log) {
        String obs = log.getObservacao() == null
                ? ""
                : log.getObservacao().replace(";", ",").replace("\n", " ").replace("\r", " ").trim();

        return String.join(";",
                String.valueOf(numeroConta),
                log.getDataHora().toString(),
                limpar(log.getTipo()),
                String.format(Locale.US, "%.2f", log.getValor()),
                obs
        );
    }

    private String limpar(String valor) {
        return valor == null ? "" : valor.replace(";", ",").trim();
    }
}
