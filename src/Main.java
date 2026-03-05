import br.com.desafio2.Animais.Cachorro;
import br.com.desafio2.Animais.Gato;
import br.com.desafio2.Carro.ModeloCarro;
import br.com.desafio2.ContaBancaria.ContaBancaria;
import br.com.desafio2.ContaBancaria.ContaCorrente;
import br.com.desafio2.NumerosPrimos.GeradorPrimo;
import br.com.desafio2.NumerosPrimos.VerificadorPrimo;

public class Main {
    public static void main(String[] args) {


        ModeloCarro carro1 = new ModeloCarro();
        carro1.setNome("Sandero");
        carro1.setPrecoAno1(1000);
        carro1.setPrecoAno2(2500.50);
        carro1.setPrecoAno3(3000);
        carro1.ExibirPrecos();
        carro1.comparacaoPreco();
        System.out.println("-".repeat(30));
        //===========================================
        Cachorro cachorro1 = new Cachorro();
        cachorro1.emitirSom();
        cachorro1.abanarRabo();

        Gato gato1 = new Gato();
        gato1.emitirSom();
        gato1.arranharMoveis();
        System.out.println("-".repeat(30));
        //===========================================

        ContaCorrente conta1 = new ContaCorrente();
        conta1.consultarSaldo();
        conta1.depositar(1000);
        conta1.sacar(200);
        conta1.cobrarTarifaMensal(400);
        System.out.println("-".repeat(30));
        //===========================================
        VerificadorPrimo verificador = new VerificadorPrimo();
        verificador.verificarSeEhPrimo(17);
        verificador.listarPrimos(20); // Método herdado da classe mãe!

        System.out.println("-".repeat(30));

        // Usando o Gerador
        GeradorPrimo gerador = new GeradorPrimo();
        int proximo = gerador.gerarProximoPrimo(17);
        System.out.println("O próximo primo depois de 17 é: " + proximo);
    }
}


