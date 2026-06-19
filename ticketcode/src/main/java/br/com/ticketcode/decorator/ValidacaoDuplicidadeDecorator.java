package br.com.ticketcode.decorator;

import br.com.ticketcode.model.Ticket;

import java.util.HashSet;
import java.util.Set;

public class ValidacaoDuplicidadeDecorator implements ServicoDeTicket {

    private final Set<Integer> ticketsProcessados = new HashSet<>();
    private final ServicoDeTicket servicoBase;

    public ValidacaoDuplicidadeDecorator(ServicoDeTicket servicoBase) {
        this.servicoBase = servicoBase;
    }

    @Override
    public String registrar(Ticket ticket) {
        boolean ticketNovo = ticketsProcessados.add(ticket.getNumeroTicket());

        if (!ticketNovo) {
            throw new IllegalStateException("Chamado #" + ticket.getNumeroTicket()
                    + " já passou pela validação de duplicidade");
        }

        return servicoBase.registrar(ticket);
    }
}
