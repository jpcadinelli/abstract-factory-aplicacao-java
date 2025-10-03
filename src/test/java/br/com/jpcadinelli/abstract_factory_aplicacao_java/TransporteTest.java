package br.com.jpcadinelli.abstract_factory_aplicacao_java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TransporteTest {

    @Test
    void deveCalcularPrecoEntregaMoto() {
        Moto moto = new Moto();
        double preco = moto.calcularPrecoEntrega(5.0); // 5kg
        assertEquals(10.0, preco);
    }

    @Test
    void deveCalcularPrecoEntregaCarro() {
        Carro carro = new Carro();
        double preco = carro.calcularPrecoEntrega(10.0); // 10kg
        assertEquals(25.0, preco);
    }
}
