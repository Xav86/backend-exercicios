package org.example;
import java.util.ArrayList;

public class MusicCloud {
    private ArrayList<Musica> musicasDisponiveis;

    public MusicCloud() {
        musicasDisponiveis = new ArrayList<>();
        carregarMusicas();
    }

    private void carregarMusicas() {
        musicasDisponiveis.add(new Musica("Macarena", "Los Del Rio"));
        musicasDisponiveis.add(new Musica("Evidências", "Chitãozinho & Xororó"));
        musicasDisponiveis.add(new Musica("Thriller", "Michael Jackson"));
        musicasDisponiveis.add(new Musica("Bohemian Rhapsody", "Queen"));
    }

    public Musica buscarMusicaPorTitulo(String titulo) throws Exception {
        for (Musica musica : musicasDisponiveis) {
            if (musica.getTitulo().equalsIgnoreCase(titulo)) {
                return musica;
            }
        }
        throw new Exception("A música " + titulo + " não foi encontrada no sistema.");
    }
}

