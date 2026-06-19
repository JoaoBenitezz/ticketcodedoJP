package br.com.ticketcode.strategy;

import br.com.ticketcode.model.Ticket;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GerenciadorDeSLA {

    private static final DateTimeFormatter FORMATO_PRAZO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public void exibirPrazo(Ticket ticket, CalculadoraDeSLA calculadora) {
        LocalDateTime abertura = LocalDateTime.now();
        LocalDateTime prazo = calculadora.calcularPrazo(abertura);

        System.out.println("Chamado #" + ticket.getNumeroTicket() + " - " + ticket.getTitulo());
        System.out.println("Regra aplicada: " + calculadora.getNivelDescricao());
        System.out.println("Criado em: " + abertura.format(FORMATO_PRAZO));
        System.out.println("Prazo final: " + prazo.format(FORMATO_PRAZO));
        System.out.println();
    }
}
