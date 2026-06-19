package br.com.ticketcode.observer;

import java.time.format.DateTimeFormatter;

public class ConfirmacaoSolicitanteObserver implements TicketAbertoObserver {

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public void aoAbrirTicket(TicketAbertoEvento evento) {
        String prazo = evento.getPrazoAtendimento().format(FORMATO_DATA);

        System.out.println("[CONFIRMAÇÃO] " + evento.getEmailSolicitante()
                + " recebeu a confirmação do chamado #" + evento.getNumeroTicket()
                + ". Prazo estimado: " + prazo);
    }
}
