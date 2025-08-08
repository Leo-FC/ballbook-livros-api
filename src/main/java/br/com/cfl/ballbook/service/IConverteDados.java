package br.com.cfl.ballbook.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
