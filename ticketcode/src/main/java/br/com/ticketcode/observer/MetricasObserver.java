package br.com.ticketcode.observer;

import java.util.HashMap;
import java.util.Map;

public class MetricasObserver implements TicketAbertoObserver {

    private final Map<String, Integer> totalPorCategoria = new HashMap<>();

    @Override
    public void aoAbrirTicket(TicketAbertoEvento evento) {
        String categoria = evento.getNomeCategoria();
        totalPorCategoria.merge(categoria, 1, Integer::sum);

        System.out.println("[INDICADORES] " + categoria + " possui "
                + totalPorCategoria.get(categoria) + " chamado(s) registrado(s)");
    }
}
