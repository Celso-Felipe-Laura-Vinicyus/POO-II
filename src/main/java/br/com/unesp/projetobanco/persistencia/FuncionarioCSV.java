/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.unesp.projetobanco.persistencia;
        
import br.com.unesp.projetobanco.model.endereco.Endereco;
import br.com.unesp.projetobanco.model.funcionario.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 *
 * @author Celso
 * 
 * A classe "FuncionarioCSV" funciona da mesma maneira que "ClienteCSV", porém para o gerenciamento de funcionários.
 */
public class FuncionarioCSV {
    private final String caminhoArquivo;
    private final FuncionarioFactory funcionarioFactory;

    public FuncionarioCSV() {
        this("data/funcionarios.csv", new FuncionarioFactory());
    }

    public FuncionarioCSV(String caminhoArquivo, FuncionarioFactory funcionarioFactory) {
        this.caminhoArquivo = caminhoArquivo;
        this.funcionarioFactory = funcionarioFactory;
    }

    public void salvar(List<Funcionario> funcionarios) throws IOException {
        File arquivo = new File(caminhoArquivo);
        if (arquivo.getParentFile() != null) {
            arquivo.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8))) {

            writer.write("TIPO;NOME;CPF;SALARIO;RUA;NUMERO;BAIRRO;CIDADE;ESTADO;CEP;TELEFONE;AGENCIA;BONUS;SETOR;HORAS_EXTRAS;AREA");
            writer.newLine();

            for (Funcionario f : funcionarios) {
                writer.write(converterParaLinha(f));
                writer.newLine();
            }
        }
    }

    public List<Funcionario> carregar() throws IOException {
        List<Funcionario> funcionarios = new ArrayList<>();
        File arquivo = new File(caminhoArquivo);

        if (!arquivo.exists()) {
            return funcionarios;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {

            reader.readLine(); // Pula o cabeçalho
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    funcionarios.add(converterParaObjeto(linha));
                }
            }
        }
        return funcionarios;
    }

    private String converterParaLinha(Funcionario f) {
        Endereco e = f.getEndereco();
        String tipo = "FUNCIONARIO";
        String agencia = "";
        double bonus = 0.0;
        String setor = "";
        double horasExtras = 0.0;
        String area = "";

        if (f instanceof Gerente g) {
            tipo = FuncionarioFactory.GERENTE;
            agencia = g.getAgencia();
            bonus = g.getBonus();
        } else if (f instanceof Diretor d) {
            tipo = FuncionarioFactory.DIRETOR;
            area = d.getArea();
        } else if (f instanceof TecnicoBancario t) {
            tipo = FuncionarioFactory.TECNICO_BANCARIO;
            setor = t.getSetor();
            horasExtras = t.getHorasExtras();
        }

        return String.join(";",
                tipo,
                limpar(f.getNome()),
                limpar(f.getCpf()),
                String.format(Locale.US, "%.2f", f.getSalario()),
                limpar(e.getRua()),
                String.valueOf(e.getNumero()),
                limpar(e.getBairro()),
                limpar(e.getCidade()),
                limpar(e.getEstado()),
                limpar(e.getCep()),
                limpar(e.getTelefone()),
                limpar(agencia),
                String.format(Locale.US, "%.2f", bonus),
                limpar(setor),
                String.format(Locale.US, "%.2f", horasExtras),
                limpar(area)
        );
    }

    private Funcionario converterParaObjeto(String linha) {
        String[] d = linha.split(";", -1);
        String tipo = d[0];

        Endereco endereco = new Endereco(
                d[4],
                Integer.parseInt(d[5]),
                d[6],
                d[7],
                d[8],
                d[9],
                d[10]
        );

        DadosFuncionario dados = new DadosFuncionario();
        dados.setNome(d[1]);
        dados.setCpf(d[2]);
        dados.setSalario(Double.parseDouble(d[3]));
        dados.setEndereco(endereco);
        dados.setAgencia(d[11]);
        dados.setBonus(Double.parseDouble(d[12]));
        dados.setSetor(d[13]);
        dados.setHorasExtras(Double.parseDouble(d[14]));
        dados.setArea(d[15]);

        return funcionarioFactory.criar(tipo, dados);
    }

    private String limpar(String valor) {
        return valor == null ? "" : valor.replace(";", ",").trim();
    }
}
