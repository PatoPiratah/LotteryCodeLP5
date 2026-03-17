package inicio.tests.lottery;

import inicio.lottery.Premiacao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PremiacaoTest {

    private final Premiacao premio = new Premiacao();
    private static final double POOL  = 1_000.0;
    private static final double DELTA = 0.001;

    @Test
    void seisAcertos() {
        assertEquals(POOL, premio.calcularPremio(6, POOL), DELTA);
    }

    @Test
    void cincoAcertos() {
        assertEquals(200.0, premio.calcularPremio(5, POOL), DELTA);
    }

    @Test
    void quatroAcertos() {
        assertEquals(50.0, premio.calcularPremio(4, POOL), DELTA);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    void baixosAcertos(int acertos) {
        assertEquals(0.0, premio.calcularPremio(acertos, POOL), DELTA);
    }

    @Test
    void premioAcumulado() {
        double pool = 5_000_000.0;
        assertEquals(pool, premio.calcularPremio(6, pool), DELTA);
        assertEquals(pool * 0.20, premio.calcularPremio(5, pool), DELTA);
        assertEquals(pool * 0.05, premio.calcularPremio(4, pool), DELTA);
    }
}
