package br.com.unesp.projetobanco.model.operacoes;

import br.com.unesp.projetobanco.model.conta.Conta;
import br.com.unesp.projetobanco.model.historico.Log;
import br.com.unesp.projetobanco.model.notificacao.Emissor;
import br.com.unesp.projetobanco.model.notificacao.EmissorFactory;

public class OperacaoFacade {
    private final EmissorFactory fabricaEmissor;
    private final Log log;

    public OperacaoFacade() {
        fabricaEmissor = new EmissorFactory();
        log = new Log();
    }
    
    public String processarOperacao(Conta conta, Operacao operacao){
        operacao.executar();
        //Enviando notificação
        String notificacao = null;
        if (operacao.notificacao() != null){ //Nem toda operação exibe notificação
            Emissor emissor = fabricaEmissor.criar(conta.getTitular().getEmissorPreferencia());
            notificacao = emissor.enviar(operacao.notificacao(), conta.getTitular());
        }
        //Registrando operação no log da conta
        operacao.registrarLog(log);

        return notificacao;
    }
    
    
}

