package org.example;
import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    public void mostrarPlaylist() {
        System.out.println("\nPlaylist: " + nome);
        for (Musica m : musicas) {
            System.out.println("- " + m.getTitulo());
        }
    }
}

