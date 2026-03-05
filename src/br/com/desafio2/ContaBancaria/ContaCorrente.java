package br.com.desafio2.ContaBancaria;

public class ContaCorrente extends ContaBancaria{
    double saldo2 = consultarSaldo();
    public void cobrarTarifaMensal(double tarifa) {
         saldo2-= tarifa;
        System.out.println("Valor saldo - tarifa= " + saldo2);

    }
}
