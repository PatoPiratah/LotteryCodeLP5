package inicio.lottery;


public class Premiacao {

    public static final int ACERTOS_SEXTUPLO      = 6;
    public static final int ACERTOS_QUINTUPLO = 5;
    public static final int ACERTOS_QUADRUPLO = 4;
    public static final double FRACAO_CINCO = 0.20;
    public static final double FRACAO_QUATRO = 0.05;

    public double calcularPremio(int acertos, double valorPremio) {
        return switch (acertos) {
            case ACERTOS_SEXTUPLO     -> valorPremio;
            case ACERTOS_QUINTUPLO -> valorPremio * FRACAO_CINCO;
            case ACERTOS_QUADRUPLO -> valorPremio * FRACAO_QUATRO;
            default                  -> 0.0;
        };
    }
}
