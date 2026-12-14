package br.com.unesp.projetobanco.model.notificacao;
import br.com.unesp.projetobanco.model.cliente.Cliente;


public class EmissorSMS implements Emissor{
    @Override
    public String enviar(String mensagem, Cliente cliente){
        return "Enviando SMS para " + cliente.getTelefone() + ":\n" + mensagem;
    }
}
