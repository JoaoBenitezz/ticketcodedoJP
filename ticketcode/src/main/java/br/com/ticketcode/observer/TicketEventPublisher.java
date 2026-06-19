package br.com.ticketcode.observer;

import java.util.ArrayList;
import java.util.List;

public class TicketEventPublisher {

    private final List<TicketAbertoObserver> observadores = new ArrayList<>();

    public void registrar(TicketAbertoObserver observer) {
        if (observer != null) {
            observadores.add(observer);
        }
    }

    public void remover(TicketAbertoObserver observer) {
        observadores.remove(observer);
    }

    public void publicarTicketAberto(TicketAbertoEvento evento) {
        for (TicketAbertoObserver observador : observadores) {
            try {
                observador.aoAbrirTicket(evento);
            } catch (RuntimeException erro) {
                System.out.println("[EVENTOS] Um observador foi ignorado: " + erro.getMessage());
            }
        }
    }
}
