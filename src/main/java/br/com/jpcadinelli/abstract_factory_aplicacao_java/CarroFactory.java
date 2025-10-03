package br.com.jpcadinelli.abstract_factory_aplicacao_java;

public class CarroFactory implements TransporteFactory {
    @Override
    public Transporte criarTransporte() {
        return new Carro();
    }

    @Override
    public Seguro criarSeguro() {
        return new SeguroCarro();
    }
}
