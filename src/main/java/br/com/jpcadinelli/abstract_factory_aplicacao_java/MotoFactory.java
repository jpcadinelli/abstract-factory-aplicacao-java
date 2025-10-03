package br.com.jpcadinelli.abstract_factory_aplicacao_java;

public class MotoFactory implements TransporteFactory {
    @Override
    public Transporte criarTransporte() {
        return new Moto();
    }

    @Override
    public Seguro criarSeguro() {
        return new SeguroMoto();
    }
}
