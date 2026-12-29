package br.com.unesp.projetobanco.model.notificacao;
import br.com.unesp.projetobanco.model.cliente.Cliente;


public class EmissorWhatsapp implements Emissor{
    @Override
    public String enviar(String mensagem, Cliente cliente){
        return "Enviando mensagem no Whatsapp para o número " + cliente.getTelefone() + ":\n" + mensagem;
    }
}
