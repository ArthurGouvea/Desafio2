package br.com.desafio2.ContaBancaria;

public class ContaBancaria {

    private double saldo;


    public double consultarSaldo() {
        return saldo;
    }

    public void depositar(double valorDep){
        saldo += valorDep;
        System.out.println("Saldo atual: " + saldo);
    }
    public void sacar(double valorSac) {
        saldo -= valorSac;
        System.out.println("Saldo atual: " + saldo);
    }
}
