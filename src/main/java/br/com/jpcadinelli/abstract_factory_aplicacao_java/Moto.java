package br.com.jpcadinelli.abstract_factory_aplicacao_java;

public class Moto implements Transporte {
    private static final double TAXA_POR_KG = 2.0;

    @Override
    public void entregar(double peso) {
        double preco = calcularPrecoEntrega(peso);
        System.out.println("Entrega de moto por R$ " + preco);
    }

    @Override
    public double calcularPrecoEntrega(double peso) {
        return peso * TAXA_POR_KG;
    }
}
