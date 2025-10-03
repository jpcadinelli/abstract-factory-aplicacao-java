package br.com.jpcadinelli.abstract_factory_aplicacao_java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TransporteFactoryTest {

    @Test
    void deveCriarMotoComSeguroMoto() {
        TransporteFactory factory = new MotoFactory();
        Transporte transporte = factory.criarTransporte();
        Seguro seguro = factory.criarSeguro();

        assertTrue(transporte instanceof Moto);
        assertTrue(seguro instanceof SeguroMoto);

        double precoEntrega = transporte.calcularPrecoEntrega(5.0);
        double precoSeguro = seguro.calcularValor(precoEntrega);

        assertEquals(10.0, precoEntrega);
        assertEquals(1.0, precoSeguro);
    }

    @Test
    void deveCriarCarroComSeguroCarro() {
        TransporteFactory factory = new CarroFactory();
        Transporte transporte = factory.criarTransporte();
        Seguro seguro = factory.criarSeguro();

        assertTrue(transporte instanceof Carro);
        assertTrue(seguro instanceof SeguroCarro);

        double precoEntrega = transporte.calcularPrecoEntrega(10.0);
        double precoSeguro = seguro.calcularValor(precoEntrega);

        assertEquals(25.0, precoEntrega);
        assertEquals(5.0, precoSeguro);
    }
}
