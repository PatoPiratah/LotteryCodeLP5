package inicio.lottery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BilheteLoteria {

    public static final int MIN_NUMERO = 1;
    public static final int MAX_NUMERO = 60;
    public static final int MIN_NUMEROS = 6;
    public static final int MAX_NUMEROS = 15;


    private final List<Integer> numerosSelecionados;

    public BilheteLoteria(List<Integer> numeros) {
        validar(numeros);
        this.numerosSelecionados = Collections.unmodifiableList(new ArrayList<>(numeros));
    }

    public List<Integer> getNumerosSelecionados() {
        return numerosSelecionados;
    }

    public void validar(List<Integer> numeros) {

        if (numeros == null) {
            throw new IllegalArgumentException("A lista de números não pode ser nula.");
        }

        int tam = numeros.size();
        if (tam < MIN_NUMEROS || tam > MAX_NUMEROS) {
            throw new IllegalArgumentException(
               String.format("O bilhete deve ter entre %d e %d números; recebido: %d.",
                    MIN_NUMEROS, MAX_NUMEROS, tam));
        }

        List<Integer> vistos = new ArrayList<>();
        for (Integer numero : numeros) {
            if (numero < MIN_NUMERO || numero > MAX_NUMERO) {
                throw new IllegalArgumentException(
                    String.format("O numero %d está fora do limite [%d, %d].",
                        numero, MIN_NUMERO, MAX_NUMERO));
            }
            if (vistos.contains(numero)) {
                throw new IllegalArgumentException(
                        String.format("Número duplicado detectado: %d.", numero));            }
            vistos.add(numero);
        }
    }
}
