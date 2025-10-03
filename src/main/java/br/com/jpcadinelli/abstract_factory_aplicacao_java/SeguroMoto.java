package br.com.jpcadinelli.abstract_factory_aplicacao_java;

public class SeguroMoto implements Seguro {
    private static final double PERCENTUAL = 0.10; // 10%

    @Override
    public double calcularValor(double valorEntrega) {
        return valorEntrega * PERCENTUAL;
    }

    @Override
    public void emitir(double valorEntrega) {
        double valorSeguro = calcularValor(valorEntrega);
        System.out.println("Seguro de moto emitido. Valor: R$ " + valorSeguro);
    }
}
