package inicio.lottery;

import java.util.List;

public class JogoLoteria {

    private final SorteioLoteria sorteador;
    private final Premiacao premio;

    public JogoLoteria(SorteioLoteria sorteador, Premiacao premio) {
        this.sorteador = sorteador;
        this.premio = premio;
    }

    public JogoLoteria(SorteioLoteria sorteioLoteria, Premiacao premio, SorteioLoteria sorteador, Premiacao premio1) {
        this.sorteador = sorteador;
        this.premio = premio1;
    }

    public double jogar(List<Integer> numerosSelecionados, double prizePool) {
        BilheteLoteria bilhete = new BilheteLoteria(numerosSelecionados);
        List<Integer> numerosSorteados = sorteador.sortear();
        int acertos = contarAcertos(bilhete.getNumerosSelecionados(), numerosSorteados);
        return premio.calcularPremio(acertos, prizePool);
    }

    public int contarAcertos(List<Integer> chosen, List<Integer> drawn) {
        int acertos = 0;
        for (Integer number : chosen) {
            if (drawn.contains(number)) {
                acertos++;
            }
        }
        return acertos;
    }
}
