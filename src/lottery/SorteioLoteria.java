package inicio.lottery;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SorteioLoteria {

    private static final int TAMANHO_SORTEIO = 6;

    private final Random random;

    public SorteioLoteria(Random random) {
        if (random == null) {
            throw new IllegalArgumentException("O gerador de números não pode ser nulo.");
        }
        this.random = random;
    }

    public List<Integer> sortear() {
        List<Integer> numerosSorteados = new ArrayList<>();
        while (numerosSorteados.size() < TAMANHO_SORTEIO) {
            int candidato = random.nextInt(BilheteLoteria.MAX_NUMERO) + BilheteLoteria.MIN_NUMERO;
            if (!numerosSorteados.contains(candidato)) {
                numerosSorteados.add(candidato);
            }
        }
        return List.copyOf(numerosSorteados);
    }
}
