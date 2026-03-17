package inicio.tests.lottery;

import inicio.lottery.BilheteLoteria;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BilheteLoteriaTest {

    @Test
    void criaBilheteMinimoSeisNumeros() {
        var numeros = List.of(1, 2, 3, 4, 5, 6);
        var bilhete = new BilheteLoteria(numeros);
        assertEquals(numeros, bilhete.getNumerosSelecionados());
    }

    @Test
    void criaBilheteMaximoQuinzeNumeros() {
        var numeros = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15);
        assertDoesNotThrow(() -> new BilheteLoteria(numeros));
    }

    @Test
    void criaBilheteComNumeros_Um_A_Sessenta() {
        var numeros = List.of(1, 60, 2, 59, 3, 58);
        assertDoesNotThrow(() -> new BilheteLoteria(numeros));
    }

    @Test
    void removeSequenciaNula() {
        var ex = assertThrows(IllegalArgumentException.class,
            () -> new BilheteLoteria(null));
        assertTrue(ex.getMessage().contains("Sequencia Nula!"));
    }

    @Test
    void removeMenosDeSeisNumeros() {
        var numeros = List.of(1, 2, 3, 4, 5);
        var ex = assertThrows(IllegalArgumentException.class,
            () -> new BilheteLoteria(numeros));
        assertTrue(ex.getMessage().contains("Entre 6 e 15"));
    }

    @Test
    void removeMaisDeQuinzeNumeros() {
        var numeros = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16);
        assertThrows(IllegalArgumentException.class, () -> new BilheteLoteria(numeros));
    }

    @Test
    void removeNumZero() {
        var numeros = List.of(0, 2, 3, 4, 5, 6);
        var ex = assertThrows(IllegalArgumentException.class,
            () -> new BilheteLoteria(numeros));
        assertTrue(ex.getMessage().contains("Fora do alcance!"));
    }

    @Test
    void removeMeiaUm() {
        var numeros = List.of(61, 2, 3, 4, 5, 6);
        assertThrows(IllegalArgumentException.class, () -> new BilheteLoteria(numeros));
    }

    @Test
    void removeNumNegativo() {
        var numeros = List.of(-1, 2, 3, 4, 5, 6);
        assertThrows(IllegalArgumentException.class, () -> new BilheteLoteria(numeros));
    }

    @Test
    void removeNumDuplicado() {
        var numeros = List.of(5, 5, 3, 4, 6, 7);
        var ex = assertThrows(IllegalArgumentException.class,
            () -> new BilheteLoteria(numeros));
        assertTrue(ex.getMessage().contains("Duplicado!"));
    }

    @Test
    void numerosImutaveis() {
        var bilhete = new BilheteLoteria(List.of(1, 2, 3, 4, 5, 6));
        assertThrows(UnsupportedOperationException.class,
            () -> bilhete.getNumerosSelecionados().add(7));
    }
}
