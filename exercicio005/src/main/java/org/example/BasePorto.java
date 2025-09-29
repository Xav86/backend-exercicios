package org.example;
import java.util.ArrayList;

public class BasePorto {
    private String nome;
    public ArrayList<Barco> barcosAtracados = new ArrayList<>();

    BasePorto(String nome, ArrayList<Barco> barcosAtracados){
        this.nome = nome;
        this.barcosAtracados = barcosAtracados;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void atracarBarco(Barco barco){
        barcosAtracados.add(barco);

    }
    public void desatracarBarco(Barco barco){
        if(barcosAtracados.contains(barco)){
            barcosAtracados.remove(barco);
        }
    }
}
