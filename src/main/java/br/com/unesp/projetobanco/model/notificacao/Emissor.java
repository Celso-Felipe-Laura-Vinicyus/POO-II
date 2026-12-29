package br.com.unesp.projetobanco.model.notificacao;

import br.com.unesp.projetobanco.model.cliente.Cliente;

public interface Emissor {
    String enviar(String mensagem, Cliente cliente);
}
