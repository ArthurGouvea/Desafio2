package br.com.desafio2.Carro;

public class Carro {
    private double precoAno1;
    private double precoAno2;
    private double precoAno3;
    private String nome;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPrecoAno1(double precoAno1) {
        this.precoAno1 = precoAno1;
    }

    public void setPrecoAno2(double precoAno2) {
        this.precoAno2 = precoAno2;
    }

    public void setPrecoAno3(double precoAno3) {
        this.precoAno3 = precoAno3;
    }

    public void ExibirPrecos() {
        System.out.println(precoAno1);
        System.out.println(precoAno2);
        System.out.println(precoAno3);
    }

    public void comparacaoPreco() {

        double maior = Math.max(precoAno1, Math.max(precoAno2, precoAno3));


        double menor = Math.min(precoAno1, Math.min(precoAno2, precoAno3));

        System.out.println(nome);
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
    }
}
