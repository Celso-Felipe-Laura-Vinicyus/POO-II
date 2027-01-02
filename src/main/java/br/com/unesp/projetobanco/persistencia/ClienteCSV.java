/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.unesp.projetobanco.persistencia;

import br.com.unesp.projetobanco.model.cliente.Cliente;
import br.com.unesp.projetobanco.model.cliente.ClienteFactory;
import br.com.unesp.projetobanco.model.cliente.ClientePF;
import br.com.unesp.projetobanco.model.cliente.ClientePJ;
import br.com.unesp.projetobanco.model.endereco.Endereco;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Celso
 * 
 * A classes ClienteCSV tem o objetivo de fazer a comunicação entre o arquivo
 * (clientes.csv)que guardará as informações dos clientes PF e PJ cadastrados e a
 * view do cadastro de clientes  (CadastrarClienteView.java) 
 */
public class ClienteCSV {
   
    private final String caminhoArquivo;
    // Factory que instacia os clientes PF e PJ
    private final ClienteFactory clienteFactory;

    // Instância factory e delimita o caminho para salvar as informações
    public ClienteCSV() {
        this("data/clientes.csv", new ClienteFactory());
    }

    public ClienteCSV(String caminhoArquivo, ClienteFactory clienteFactory) {
        this.caminhoArquivo = caminhoArquivo;
        this.clienteFactory = clienteFactory;
    }

    /** Salva os clientes em clientes.csv, informa erro casso não seja possível fazer a escrita.
     * Cria um novo diretório ou sobreescreve caso ele já exista.
     * 
     * @param clientes Lista de clientes que sera mantida
     * @throws IOException 
     */ 
    public void salvar(List<Cliente> clientes) throws IOException {
        File arquivo = new File(caminhoArquivo);
        if (arquivo.getParentFile() != null) {
            arquivo.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8))) {

            writer.write("TIPO;DOCUMENTO;NOME_OU_RAZAO;TELEFONE;EMAIL;EMISSOR_PREFERENCIA;RUA;NUMERO;BAIRRO;CIDADE;ESTADO;CEP;TELEFONE_ENDERECO");
            writer.newLine();

            for (Cliente c : clientes) {
                writer.write(converterParaLinha(c));
                writer.newLine();
            }
        }
    }
    
    /** Carrega a lista de clientes que foram mantidos. Se o arquivo não existir,
     * retorna lista vazia e não lança erro.
     * @return Lista de Clientes.
     * @throws IOException em caso de falha na leitura.
     */
    public List<Cliente> carregar() throws IOException {
        List<Cliente> clientes = new ArrayList<>();
        File arquivo = new File(caminhoArquivo);

        if (!arquivo.exists()) {
            return clientes;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {

            reader.readLine(); // Pula a primeira linha do csv.
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    Cliente cliente = converterParaObjeto(linha);
                    if (cliente != null) {
                        clientes.add(cliente);
                    }
                }
            }
        }
        return clientes;
    }

    private String converterParaLinha(Cliente c) {
        Endereco e = c.getEndereco();
        String tipo;
        String documento;

        if (c instanceof ClientePF pf) {
            tipo = ClienteFactory.PESSOA_FISICA;
            documento = pf.getCpf();
        } else if (c instanceof ClientePJ pj) {
            tipo = ClienteFactory.PESSOA_JURIDICA;
            documento = pj.getCnpj();
        } else {
            throw new IllegalArgumentException("Tipo de cliente não suportado: " + c.getClass().getSimpleName());
        }

        return String.join(";",
                tipo,
                limpar(documento),
                limpar(c.getNome()),
                limpar(c.getTelefone()),
                limpar(c.getEmail()),
                limpar(c.getEmissorPreferencia()),
                limpar(e.getRua()),
                String.valueOf(e.getNumero()),
                limpar(e.getBairro()),
                limpar(e.getCidade()),
                limpar(e.getEstado()),
                limpar(e.getCep()),
                limpar(e.getTelefone())
        );
    }

    private Cliente converterParaObjeto(String linha) {
        String[] d = linha.split(";", -1);
        String tipo = d[0];
        String documento = d[1];
        String nomeOuRazao = d[2];
        String telefone = d[3];
        String email = d[4];
        String emissorPreferencia = d[5];

        Endereco endereco = new Endereco(
                d[6],
                Integer.parseInt(d[7]),
                d[8],
                d[9],
                d[10],
                d[11],
                d[12]
        );
        // Cria através da factory de clientes 
        return clienteFactory.criar(
                tipo, telefone, email, endereco, emissorPreferencia, nomeOuRazao, documento
        );
    }

    private String limpar(String valor) {
        return valor == null ? "" : valor.replace(";", ",").trim();
    }
}
