package br.com.jpcadinelli.abstract_factory_aplicacao_java;

public class Carro implements Transporte {
    private static final double TAXA_FIXA = 10.0;
    private static final double TAXA_POR_KG = 1.5;

    @Override
    public void entregar(double peso) {
        double preco = calcularPrecoEntrega(peso);
        System.out.println("Entrega de carro por R$ " + preco);
    }

    @Override
    public double calcularPrecoEntrega(double peso) {
        return TAXA_FIXA + (peso * TAXA_POR_KG);
    }
}
