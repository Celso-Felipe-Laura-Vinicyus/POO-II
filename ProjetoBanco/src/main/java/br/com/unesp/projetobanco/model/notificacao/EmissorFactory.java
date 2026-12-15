package br.com.unesp.projetobanco.model.notificacao;

public class EmissorFactory {
    public static final String SMS = "SMS";
    public static final String EMAIL = "EMAIL";
    public static final String WHATSAPP = "WHATSAPP";
    
    public Emissor criar(String tipo){
        return switch (tipo){
            case SMS -> new EmissorSMS();
            case EMAIL -> new EmissorEmail();
            case WHATSAPP -> new EmissorWhatsapp();
            default -> throw new IllegalArgumentException("Tipo de emissor não suportado");
        };
    }
    
}
