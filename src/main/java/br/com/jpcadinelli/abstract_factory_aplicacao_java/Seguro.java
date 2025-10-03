package br.com.jpcadinelli.abstract_factory_aplicacao_java;

public interface Seguro {
    double calcularValor(double valorEntrega);
    void emitir(double valorEntrega);
}
