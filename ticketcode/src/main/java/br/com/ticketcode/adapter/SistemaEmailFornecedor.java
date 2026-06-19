package br.com.ticketcode.adapter;

public class SistemaEmailFornecedor {

    public void enviarMensagem(String destinatario, String assunto, String corpo) {
        System.out.println("[SERVIÇO DE E-MAIL] Destinatário: " + destinatario);
        System.out.println("[SERVIÇO DE E-MAIL] Assunto: " + assunto);
        System.out.println("[SERVIÇO DE E-MAIL] Mensagem: " + corpo);
    }

    public void enviarAlerta(String destinatario, String codigoAlerta, String detalhe) {
        System.out.println("[SERVIÇO DE E-MAIL] Alerta " + codigoAlerta);
        System.out.println("[SERVIÇO DE E-MAIL] Para: " + destinatario + " | " + detalhe);
    }
}
