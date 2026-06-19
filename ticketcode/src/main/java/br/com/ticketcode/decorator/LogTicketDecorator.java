package br.com.ticketcode.decorator;

import br.com.ticketcode.model.Ticket;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogTicketDecorator implements ServicoDeTicket {

    private static final DateTimeFormatter FORMATO_LOG =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final ServicoDeTicket proximoServico;

    public LogTicketDecorator(ServicoDeTicket proximoServico) {
        this.proximoServico = proximoServico;
    }

    @Override
    public String registrar(Ticket ticket) {
        registrarLog("Iniciando gravação do chamado #" + ticket.getNumeroTicket());

        String retorno = proximoServico.registrar(ticket);

        registrarLog("Chamado #" + ticket.getNumeroTicket() + " gravado e liberado para triagem");
        return retorno;
    }

    private void registrarLog(String mensagem) {
        System.out.println("[AUDITORIA] " + LocalDateTime.now().format(FORMATO_LOG) + " - " + mensagem);
    }
}
