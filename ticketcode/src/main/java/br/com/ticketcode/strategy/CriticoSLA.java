package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

class CriticoSLA implements CalculadoraDeSLA {

    private static final int HORAS_ATENDIMENTO = 2;

    @Override
    public LocalDateTime calcularPrazo(LocalDateTime abertura) {
        return abertura.plusHours(HORAS_ATENDIMENTO);
    }

    @Override
    public String getNivelDescricao() {
        return "CRÍTICO - atendimento sugerido em até " + HORAS_ATENDIMENTO + " horas";
    }
}
