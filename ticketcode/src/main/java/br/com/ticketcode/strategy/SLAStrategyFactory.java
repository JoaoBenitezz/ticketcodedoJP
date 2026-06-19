package br.com.ticketcode.strategy;

public class SLAStrategyFactory {

    private SLAStrategyFactory() {
    }

    public static CalculadoraDeSLA criar(NivelUrgencia nivel) {
        if (nivel == null) {
            throw new IllegalArgumentException("Informe um nível de urgência para calcular o SLA");
        }

        return switch (nivel) {
            case CRITICO -> new CriticoSLA();
            case ALTO -> new AltoSLA();
            case MEDIO -> new MedioSLA();
            case BAIXO -> new BaixoSLA();
            case PLANEJADO -> new PlanejadoSLA();
        };
    }
}
