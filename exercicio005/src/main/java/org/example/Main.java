package org.example;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Personagem> inimigos = new ArrayList<>();
        inimigos.add(new Personagem("Esqueleto", 100, 10));
        inimigos.add(new Personagem("Zumbi", 50, 5));
        inimigos.add(new Personagem("Creeper", 75, 15));

        Personagem jogador = new Personagem("Steve", 100, 20);

        Random random = new Random();

        while (jogador.vida > 0) {
            boolean todosInimigosDerrotados = true;
            for (Personagem inimigo : inimigos) {
                if (inimigo.vida > 0) {
                    todosInimigosDerrotados = false;
                    break;
                }
            }

            if (todosInimigosDerrotados) {
                System.out.println("Todos os inimigos foram derrotados! Você venceu!");
                break;
            }

            Personagem inimigoEscolhido = inimigos.get(random.nextInt(inimigos.size()));

            while (inimigoEscolhido.vida <= 0) {
                inimigoEscolhido = inimigos.get(random.nextInt(inimigos.size()));
            }

            jogador.atacar(inimigoEscolhido);

            for (Personagem inimigo : inimigos) {
                if (inimigo.vida > 0 && jogador.vida > 0) {
                    inimigo.atacar(jogador);
                }
            }
        }

        if (jogador.vida <= 0) {
            System.out.println("Steve foi derrotado pelos inimigos!");
        }

        /*========================*/

        Barco.Implementando();

        /*==============*/

        Scanner scanner = new Scanner(System.in);
        MusicCloud cloud = new MusicCloud();

        System.out.print("Digite o nome da sua playlist: ");
        String nomePlaylist = scanner.nextLine();
        Playlist playlist = new Playlist(nomePlaylist);

        while (true) {
            System.out.print("\nDigite o nome da música (ou 'sair' para terminar): ");
            String nomeMusica = scanner.nextLine();

            if (nomeMusica.equalsIgnoreCase("sair")) {
                break;
            }

            try {
                Musica musica = cloud.buscarMusicaPorTitulo(nomeMusica);
                playlist.adicionarMusica(musica);
                System.out.println("Você adicionou a música " + musica.getTitulo() + " na playlist.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        playlist.mostrarPlaylist();
        scanner.close();

        /* ============ */

        Postagem.Implementando();
    }
}
