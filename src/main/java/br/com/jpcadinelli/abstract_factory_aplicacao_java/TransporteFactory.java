package br.com.jpcadinelli.abstract_factory_aplicacao_java;

public interface TransporteFactory {
    Transporte criarTransporte();
    Seguro criarSeguro();
}
