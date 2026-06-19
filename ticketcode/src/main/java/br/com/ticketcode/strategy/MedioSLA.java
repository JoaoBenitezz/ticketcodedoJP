package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

class MedioSLA implements CalculadoraDeSLA {

    private static final int HORAS_ATENDIMENTO = 18;

    @Override
    public LocalDateTime calcularPrazo(LocalDateTime abertura) {
        return abertura.plusHours(HORAS_ATENDIMENTO);
    }

    @Override
    public String getNivelDescricao() {
        return "MÉDIO - atendimento sugerido em até " + HORAS_ATENDIMENTO + " horas";
    }
}
