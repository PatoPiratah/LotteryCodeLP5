package inicio.tests.lottery;

import inicio.lottery.SorteioLoteria;
import inicio.lottery.BilheteLoteria;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SorteioLoteriaTest {

    @Test
    void verificaTamanho() {
        var tamanho = new SorteioLoteria(new Random(42L));
        List<Integer> sortear = tamanho.sortear();
        assertEquals(6, sortear.size());
    }

    @Test
    void verificaRepeticao() {
        var tamanho = new SorteioLoteria(new Random(42L));
        List<Integer> sortear = tamanho.sortear();
        assertEquals(sortear.size(), new HashSet<>(sortear).size());
    }

    @Test
    void verificaIntervalo() {
        var tamanho = new SorteioLoteria(new Random(42L));
        for (Integer num : tamanho.sortear()) {
            assertTrue(num >= BilheteLoteria.MIN_NUMERO);
            assertTrue(num <= BilheteLoteria.MAX_NUMERO);
        }
    }

    @Test
    void fixador() {
        long seed = 999L;
        List<Integer> primeiro  = new SorteioLoteria(new Random(seed)).sortear();
        List<Integer> segunda = new SorteioLoteria(new Random(seed)).sortear();
        assertEquals(primeiro, segunda, "A mesma semente deve produzir o mesmo sorteio.");
    }

    @Test
    void nullAleatorio() {
        assertThrows(IllegalArgumentException.class, () -> new SorteioLoteria(null));
    }
}
