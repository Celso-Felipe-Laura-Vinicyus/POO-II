/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.unesp.projetobanco.persistencia;

import br.com.unesp.projetobanco.model.cliente.Cliente;
import br.com.unesp.projetobanco.model.cliente.ClientePF;
import br.com.unesp.projetobanco.model.cliente.ClientePJ;
import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.conta.ContaCorrente;
import br.com.unesp.projetobanco.model.conta.ContaPoupanca;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 *
 * @author Celso
 * 
 * A classe "ContaCSV" funciona da mesma maneira que "ClienteCSV", porém para contas.
 */
public class ContaCSV {
    private final String caminhoArquivo;

    public ContaCSV() {
        this("data/contas.csv");
    }

    public ContaCSV(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public void salvar(List<Conta> contas) throws IOException {
        File arquivo = new File(caminhoArquivo);
        if (arquivo.getParentFile() != null) {
            arquivo.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8))) {

            writer.write("TIPO_CONTA;NUMERO;DOCUMENTO_TITULAR;SALDO;LIMITE");
            writer.newLine();

            for (Conta conta : contas) {
                writer.write(converterParaLinha(conta));
                writer.newLine();
            }
        }
    }

    public List<Conta> carregar(List<Cliente> clientesCarregados) throws IOException {
        List<Conta> contas = new ArrayList<>();
        File arquivo = new File(caminhoArquivo);

        if (!arquivo.exists()) {
            return contas;
        }

        // Indexa clientes por CPF/CNPJ para reconstruir a referência de titular
        Map<String, Cliente> mapaClientes = new HashMap<>();
        for (Cliente c : clientesCarregados) {
            mapaClientes.put(extrairDocumento(c), c);
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {

            reader.readLine(); // Pula o cabeçalho
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    Conta conta = converterParaObjeto(linha, mapaClientes);
                    if (conta != null) {
                        contas.add(conta);
                    }
                }
            }
        }
        return contas;
    }

    private String converterParaLinha(Conta conta) {
        String tipo = (conta instanceof ContaCorrente) ? "CORRENTE" : "POUPANCA";
        String documentoTitular = extrairDocumento(conta.getTitular());
        String saldo = String.format(Locale.US, "%.2f", conta.getSaldo());
        double limiteValor = (conta instanceof ContaCorrente cc) ? cc.getLimite() : 0.0;
        String limite = String.format(Locale.US, "%.2f", limiteValor);

        return String.join(";",
                tipo,
                String.valueOf(conta.getNumero()),
                documentoTitular,
                saldo,
                limite
        );
    }

    private Conta converterParaObjeto(String linha, Map<String, Cliente> mapaClientes) {
        String[] d = linha.split(";", -1);
        String tipo = d[0];
        int numero = Integer.parseInt(d[1]);
        String documentoTitular = d[2];
        double saldo = Double.parseDouble(d[3]);
        double limite = Double.parseDouble(d[4]);

        Cliente titular = mapaClientes.get(documentoTitular);
        if (titular == null) {
            return null; // Evita conta órfã caso o cliente não exista no CSV
        }

        Conta conta = switch (tipo) {
            case "CORRENTE" -> new ContaCorrente(numero, titular, limite);
            case "POUPANCA" -> new ContaPoupanca(numero, titular);
            default -> throw new IllegalArgumentException("Tipo de conta inválido: " + tipo);
        };

        if (saldo != 0.0) {
            conta.deposita(saldo);
        }
        return conta;
    }

    private String extrairDocumento(Cliente c) {
        if (c instanceof ClientePF pf) {
            return pf.getCpf();
        } else if (c instanceof ClientePJ pj) {
            return pj.getCnpj();
        }
        return "";
    }
}
