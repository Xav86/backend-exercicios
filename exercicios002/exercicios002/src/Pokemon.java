import java.util.Random;
import java.util.Scanner;

public class Pokemon {
    String[] nomes;
    String[] tipos;

    Pokemon(String[] nomes, String[] tipos) {
        this.nomes = nomes;
        this.tipos = tipos;
    }

    public void GerarPokemon() {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantos Pokémon deseja gerar? ");
        int quantidade = scanner.nextInt();

        for (int i = 0; i < quantidade; i++) {
            String nome = nomes[random.nextInt(nomes.length)];
            String tipo = tipos[random.nextInt(tipos.length)];
            int nivel = 1 + random.nextInt(100);

            System.out.println(nome + " é um Pokémon do tipo " + tipo + " de nível " + nivel + ".");
        }
    }

}
