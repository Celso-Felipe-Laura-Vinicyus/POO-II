package br.com.unesp.projetobanco.model.notificacao;
import br.com.unesp.projetobanco.model.cliente.Cliente;


public class EmissorEmail implements Emissor{
    @Override
    public String enviar(String mensagem, Cliente cliente){
        return "Enviando email para " + cliente.getEmail() + ":\n" + mensagem;
    }
}
