package br.com.ticketcode.decorator;

import br.com.ticketcode.model.Ticket;

import java.util.ArrayList;
import java.util.List;

public class TicketServiceImpl implements ServicoDeTicket {

    private final List<Ticket> chamadosRegistrados = new ArrayList<>();

    @Override
    public String registrar(Ticket ticket) {
        chamadosRegistrados.add(ticket);
        return "Chamado #" + ticket.getNumeroTicket()
                + " salvo na base local. Total atual: " + chamadosRegistrados.size();
    }
}
