package org.example;

import java.util.ArrayList;

public class Barco {
    private String nome;
    private double tamanho;

    public Barco(String nome, double tamanho){
        this.nome = nome;
        this.tamanho = tamanho;
    }
    public double getTamanho() {
        return tamanho;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTamanho(double tamanho) {
        this.tamanho = tamanho;
    }

    public static void Implementando(){
        ArrayList<Barco> barcos = new ArrayList<>();
        barcos.add(new Barco("Galeão", 60));
        barcos.add(new Barco("Baia Negra", 4));
        barcos.add(new Barco("Saia curta", 2));
        barcos.add(new Barco("Olho cego", 12));
        barcos.add(new Barco("Yeasterday", 22));

        PortoPequeno portinho = new PortoPequeno("Portinho", new ArrayList<Barco>());
        PortoGrande portao = new PortoGrande("Portão", new ArrayList<Barco>());

        for(Barco barco: barcos){
            portinho.atracarBarco(barco);
            portao.atracarBarco(barco);
        }
    }
}
