package br.com.jpcadinelli.abstract_factory_aplicacao_java;

public interface Transporte {
    void entregar(double peso);
    double calcularPrecoEntrega(double peso);
}
