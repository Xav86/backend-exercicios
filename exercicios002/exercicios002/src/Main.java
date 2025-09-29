import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.Vector;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Inicializando processos...");
        gerarSenhas();
        gerarJogador();
        geradorDePokemon();
    }

    static void gerarSenhas() {
        Senha senha = new Senha();

        senha.ImprimeSenha();
    }

    static void gerarJogador() {
        String[] nomes = {"Calebe", "Caio", "Gabriel2", "Gustavo2"};
        String[] sobrenomes = {"Arlan", "Lopes", "Rabello", "dos Santos"};
        String[] posicoes = {"goleiro", "zagueiro", "atacante", "lateral"};
        String[] times = {"Tropa", "Los nosotros", "Border", "Bahianos"};
        Vector<Jogador> Jogadores = new Vector<Jogador>();
        Random random = new Random();

        for(int i=0; i<11; i++){
            Jogadores.add(new Jogador(
                nomes[random.nextInt(nomes.length)],
                sobrenomes[random.nextInt(sobrenomes.length)],
                posicoes[random.nextInt(sobrenomes.length)],
                times[random.nextInt(times.length)],
                random.nextInt(18,50)));
        }

        for(Jogador jogador : Jogadores) {
            System.out.println(jogador.nome + " " + jogador.sobrenome + " é um jogador excepcional de " + jogador.idade + " anos que atua como " + jogador.posicao + " no time " + jogador.time);
        }
    }

    static void geradorDePokemon() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] nomes = {"Bulbasaur", "Charmander", "Squirtle", "Chikorita", "Cyndaquil", "Totodile", "Treecko", "Torchic", "Mudkip", "Pikachu"};
        String[] tipos = {"Planta", "Fogo", "Água", "Elétrico"};

        Pokemon pokemon = new Pokemon(nomes, tipos);

        pokemon.GerarPokemon();
    }
}