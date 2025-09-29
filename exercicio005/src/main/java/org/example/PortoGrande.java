package org.example;

import java.util.ArrayList;

public class PortoGrande extends BasePorto{


    PortoGrande(String nome, ArrayList<Barco> barcosAtracados) {
        super(nome, barcosAtracados);
    }

    @Override
    public void atracarBarco(Barco barco) {
         if (barco.getTamanho() >= 10) {
            barcosAtracados.add(barco);
             System.out.println(barco.getNome() + " foi atracado em "+ this.getNome());

         }
    }
}
