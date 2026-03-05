package br.com.desafio2.NumerosPrimos;

public class VerificadorPrimo extends NumerosPrimos {
    public void verificarSeEhPrimo(int n) {
        if (verificarPrimalidade(n)) {
            System.out.println(n + " é um número primo.");
        } else {
            System.out.println(n + " não é primo.");
        }
    }
}
