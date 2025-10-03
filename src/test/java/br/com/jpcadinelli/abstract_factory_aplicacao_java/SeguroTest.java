package br.com.jpcadinelli.abstract_factory_aplicacao_java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeguroTest {

    @Test
    void deveCalcularSeguroMoto() {
        SeguroMoto seguroMoto = new SeguroMoto();
        double valor = seguroMoto.calcularValor(10.0); // valor da entrega
        assertEquals(1.0, valor); // 10%
    }

    @Test
    void deveCalcularSeguroCarro() {
        SeguroCarro seguroCarro = new SeguroCarro();
        double valor = seguroCarro.calcularValor(25.0); // valor da entrega
        assertEquals(5.0, valor); // 20%
    }
}
