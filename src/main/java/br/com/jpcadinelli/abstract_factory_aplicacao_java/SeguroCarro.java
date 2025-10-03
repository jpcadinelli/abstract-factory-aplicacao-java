package br.com.jpcadinelli.abstract_factory_aplicacao_java;

public class SeguroCarro implements Seguro {
    private static final double PERCENTUAL = 0.20; // 20%

    @Override
    public double calcularValor(double valorEntrega) {
        return valorEntrega * PERCENTUAL;
    }

    @Override
    public void emitir(double valorEntrega) {
        double valorSeguro = calcularValor(valorEntrega);
        System.out.println("Seguro de carro emitido. Valor: R$ " + valorSeguro);
    }
}
