package org.example;

public class Personagem {
    String nome;
    int vida;
    int ataque;

    Personagem(String nome, int vida, int ataque) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
    }

    public void receberDano(int dano) {
        this.vida -= dano;

        if (this.vida <= 0) {
            this.vida = 0;
            System.out.println(this.nome + " foi derrotado!");
        }
    }

    public void atacar(Personagem alvo) {
        if (alvo.vida <= 0) {
            System.out.println("O ataque falhou! " + alvo.nome + " já foi derrotado.");
            return;
        }
        alvo.receberDano(this.ataque);
    }
}
