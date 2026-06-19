package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

class PlanejadoSLA implements CalculadoraDeSLA {

    private static final int HORAS_ATENDIMENTO = 120;

    @Override
    public LocalDateTime calcularPrazo(LocalDateTime abertura) {
        return abertura.plusHours(HORAS_ATENDIMENTO);
    }

    @Override
    public String getNivelDescricao() {
        return "PLANEJADO - atendimento sugerido em até 5 dias úteis";
    }
}
