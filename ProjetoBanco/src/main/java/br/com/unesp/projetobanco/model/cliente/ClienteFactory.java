package br.com.unesp.projetobanco.model.cliente;

import br.com.unesp.projetobanco.model.endereco.Endereco;

/**
 *
 * @author PC
 */
public class ClienteFactory {
    public static final String PESSOA_FISICA = "PESSOA_FISICA";
    public static final String PESSOA_JURIDICA = "PESSOA_JURIDICA";
    
    public Cliente criar(String tipoCliente, String telefone, String email, Endereco endereco, String emissorPreferencia,String nome, String cpf_cnpj){
        if (tipoCliente.equals(PESSOA_FISICA)){
            return new ClientePF(telefone, email, endereco, emissorPreferencia,nome, cpf_cnpj);
        }
        if (tipoCliente.equals(PESSOA_JURIDICA)){
            return new ClientePJ(telefone, email, endereco, emissorPreferencia,nome, cpf_cnpj);
        }
        return null;
    }
}
