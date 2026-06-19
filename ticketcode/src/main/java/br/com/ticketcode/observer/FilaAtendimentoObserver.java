package br.com.ticketcode.observer;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FilaAtendimentoObserver implements TicketAbertoObserver {

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final List<String> chamadosNaFila = new ArrayList<>();

    @Override
    public void aoAbrirTicket(TicketAbertoEvento evento) {
        String prazo = evento.getPrazoAtendimento().format(FORMATO_DATA);
        String resumo = montarResumoDaFila(evento, prazo);

        chamadosNaFila.add(resumo);

        System.out.println("[TRIAGEM] Chamado #" + evento.getNumeroTicket()
                + " entrou na fila. Posição atual: " + chamadosNaFila.size());
    }

    public void exibirFila() {
        System.out.println("\n--- Chamados aguardando triagem ---");

        if (chamadosNaFila.isEmpty()) {
            System.out.println("Nenhum chamado pendente no momento.");
            return;
        }

        for (int i = 0; i < chamadosNaFila.size(); i++) {
            System.out.println((i + 1) + ". " + chamadosNaFila.get(i));
        }
        System.out.println();
    }

    private String montarResumoDaFila(TicketAbertoEvento evento, String prazo) {
        return "#" + evento.getNumeroTicket()
                + " | " + evento.getTituloTicket()
                + " | " + evento.getNomeCategoria()
                + " | " + evento.getNivelUrgencia()
                + " | limite: " + prazo;
    }
}
