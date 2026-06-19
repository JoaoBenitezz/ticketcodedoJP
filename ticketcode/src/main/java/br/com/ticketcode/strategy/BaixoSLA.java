package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

class BaixoSLA implements CalculadoraDeSLA {

    private static final int HORAS_ATENDIMENTO = 48;

    @Override
    public LocalDateTime calcularPrazo(LocalDateTime abertura) {
        return abertura.plusHours(HORAS_ATENDIMENTO);
    }

    @Override
    public String getNivelDescricao() {
        return "BAIXO - atendimento sugerido em até " + HORAS_ATENDIMENTO + " horas";
    }
}
