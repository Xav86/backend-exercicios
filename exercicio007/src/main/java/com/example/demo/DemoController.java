package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class DemoController {

    private static List<Jogador> listaJogadores = new ArrayList<>();

    // Inicializa apenas uma vez
    static {
        // Titulares (0-10)
        listaJogadores.add(new Jogador("João", "Goleiro", 28));
        listaJogadores.add(new Jogador("Carlos", "Lateral Direito", 25));
        listaJogadores.add(new Jogador("Pedro", "Zagueiro", 30));
        listaJogadores.add(new Jogador("Lucas", "Zagueiro", 27));
        listaJogadores.add(new Jogador("Mateus", "Lateral Esquerdo", 24));
        listaJogadores.add(new Jogador("Rafael", "Volante", 26));
        listaJogadores.add(new Jogador("Bruno", "Meia", 29));
        listaJogadores.add(new Jogador("André", "Meia", 23));
        listaJogadores.add(new Jogador("Thiago", "Atacante", 31));
        listaJogadores.add(new Jogador("Felipe", "Atacante", 22));
        listaJogadores.add(new Jogador("Daniel", "Atacante", 28));

        // Reservas (11-20)
        listaJogadores.add(new Jogador("Marcos", "Goleiro", 24));
        listaJogadores.add(new Jogador("Henrique", "Lateral Direito", 23));
        listaJogadores.add(new Jogador("Diego", "Zagueiro", 29));
        listaJogadores.add(new Jogador("Eduardo", "Zagueiro", 26));
        listaJogadores.add(new Jogador("Fernando", "Lateral Esquerdo", 25));
        listaJogadores.add(new Jogador("Ricardo", "Volante", 27));
        listaJogadores.add(new Jogador("Vinícius", "Meia", 24));
        listaJogadores.add(new Jogador("Gabriel", "Meia", 22));
        listaJogadores.add(new Jogador("Leandro", "Atacante", 21));
        listaJogadores.add(new Jogador("Rodrigo", "Atacante", 28));
    }

    @GetMapping("/principal")
    public String listarTitulares() {
        StringBuilder resposta = new StringBuilder("Titulares:\n\n");
        for (int i = 0; i <= 10; i++) {
            resposta.append(i).append(": ").append(listaJogadores.get(i)).append("\n");
        }
        return resposta.toString();
    }

    @GetMapping("/reservas")
    public String listarReservas() {
        StringBuilder resposta = new StringBuilder("Reservas:\n\n");
        for (int i = 11; i < listaJogadores.size(); i++) {
            resposta.append(i).append(": ").append(listaJogadores.get(i)).append("\n");
        }
        return resposta.toString();
    }

    @PutMapping("/jogador/{posicao}")
    public String substituirJogador(@PathVariable int posicao) {
        if (posicao < 0 || posicao > 10) {
            return "Erro: A posição deve estar entre 0 e 10 (titulares).";
        }

        if (listaJogadores.size() <= 11) {
            return "Erro: Não há reservas disponíveis para substituição.";
        }

        // Pega o primeiro reserva (índice 11)
        Jogador reserva = listaJogadores.get(11);
        Jogador titularSubstituido = listaJogadores.get(posicao);

        // Faz a substituição
        listaJogadores.set(posicao, reserva);
        listaJogadores.remove(11); // Remove o reserva da posição original
        listaJogadores.add(titularSubstituido); // Coloca o titular antigo no final da lista (virando reserva)

        return "Substituição feita:\nSaiu: " + titularSubstituido + "\nEntrou: " + reserva;
    }
}
