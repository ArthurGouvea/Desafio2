package br.com.desafio2.NumerosPrimos;

public class GeradorPrimo extends NumerosPrimos {
    public int gerarProximoPrimo(int ultimoEncontrado) {
        int proximo = ultimoEncontrado + 1;
        while (!verificarPrimalidade(proximo)) {
            proximo++;
        }
        return proximo;
    }
}