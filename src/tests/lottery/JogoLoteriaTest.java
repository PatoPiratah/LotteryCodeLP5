package inicio.tests.lottery;
import inicio.lottery.SorteioLoteria;
import inicio.lottery.JogoLoteria;
import inicio.lottery.Premiacao;
import inicio.lottery.BilheteLoteria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class JogoLoteriaTest {

    private static final long SEED = 42L;
    private static final double VALOR_PREMIO = 10_000.0;
    private static final double DELTA = 0.001;

    private List<Integer> sorteioConhecido;
    private JogoLoteria jogo;

    @BeforeEach
    void configurar() {
        sorteioConhecido = new SorteioLoteria(new Random(SEED)).sortear();

        jogo = new JogoLoteria(
            new SorteioLoteria(new Random(SEED)),
            new Premiacao()
        );
    }

    @Test
    void seisAcertos() {
        List<Integer> seisAcertos = sorteioConhecido;
        double resultado = jogo.jogar(seisAcertos, VALOR_PREMIO);
        assertEquals(VALOR_PREMIO, resultado, DELTA);
    }

    @Test
    void cincoAcertos() {
        List<Integer> cincoAcertos = BilheteNAcertos(5);
        double resultado = new JogoLoteria(
            new SorteioLoteria(new Random(SEED)), new Premiacao()
        ).jogar(cincoAcertos, VALOR_PREMIO);
        assertEquals(VALOR_PREMIO * 0.20, resultado, DELTA);
    }

    @Test
    void quatroAcertos() {
        List<Integer> quatroAcertos = BilheteNAcertos(4);
        double resultado = new JogoLoteria(
            new SorteioLoteria(new Random(SEED)), new Premiacao()
        ).jogar(quatroAcertos, VALOR_PREMIO);
        assertEquals(VALOR_PREMIO * 0.05, resultado, DELTA);
    }

    @Test
    void baixosAcertos() {
        List<Integer> threeMatches = BilheteNAcertos(3);
        double resultado = new JogoLoteria(
            new SorteioLoteria(new Random(SEED)), new Premiacao()
        ).jogar(threeMatches, VALOR_PREMIO);
        assertEquals(0.0, resultado, DELTA);
    }

    @Test
    void bilheteInvalido() {
        List<Integer> poucosNum = List.of(1, 2, 3);
        assertThrows(IllegalArgumentException.class,
            () -> jogo.jogar(poucosNum, VALOR_PREMIO));
    }

    private List<Integer> BilheteNAcertos(int n) {
        List<Integer> bilhete = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            bilhete.add(sorteioConhecido.get(i));
        }
        int complemento = BilheteLoteria.MAX_NUMERO;
        while (bilhete.size() < BilheteLoteria.MIN_NUMEROS) {
            if (!sorteioConhecido.contains(complemento)) {
                bilhete.add(complemento);
            }
            complemento--;
        }

        return bilhete;
    }
}
