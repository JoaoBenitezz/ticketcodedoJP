package br.com.ticketcode.adapter;

import br.com.ticketcode.model.Ticket;

import java.util.HashMap;
import java.util.Map;

public class EmailNotificadorAdapter implements NotificadorDeTicket {

    private final SistemaEmailFornecedor servicoEmailExterno;
    private final Map<Integer, String> contatosPorTicket = new HashMap<>();

    public EmailNotificadorAdapter() {
        this.servicoEmailExterno = new SistemaEmailFornecedor();
    }

    @Override
    public void notificarAbertura(Ticket ticket, String prazoFormatado) {
        contatosPorTicket.put(ticket.getNumeroTicket(), ticket.getEmailSolicitante());

        String assunto = "Chamado " + ticket.getNumeroTicket() + " recebido pela central";
        String mensagem = "Olá! Seu chamado '" + ticket.getTitulo()
                + "' foi aberto. Previsão inicial: " + prazoFormatado + ".";

        servicoEmailExterno.enviarMensagem(ticket.getEmailSolicitante(), assunto, mensagem);
    }

    @Override
    public void notificarEncerramento(int numeroTicket, String resolucao) {
        String destinatario = contatosPorTicket.get(numeroTicket);

        if (destinatario == null) {
            System.out.println("[ADAPTER] Não existe e-mail salvo para o ticket " + numeroTicket);
            return;
        }

        String detalhe = "Chamado " + numeroTicket + " finalizado. Resolução: " + resolucao;
        servicoEmailExterno.enviarAlerta(destinatario, "CHAMADO_ENCERRADO", detalhe);
    }
}
