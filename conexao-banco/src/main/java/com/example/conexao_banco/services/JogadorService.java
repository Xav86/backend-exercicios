package com.example.conexao_banco.services;

import com.example.conexao_banco.models.Jogador;
import com.example.conexao_banco.repositories.JogadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class JogadorService {

    private JogadorRepository jogadorRepository;

    public JogadorService(JogadorRepository jogadorRepository) {
        this.jogadorRepository = jogadorRepository;
    }

    public Jogador saveJogador(String nome, String sobrenome, String posicao) {
        Jogador novoJogador = new Jogador();

        novoJogador.setNome(nome);
        novoJogador.setSobrenome(sobrenome);
        novoJogador.setClube("Criciúma");
        novoJogador.setIdade(18);
        novoJogador.setPosicao(posicao);

        jogadorRepository.save(novoJogador);

        return novoJogador;
    }

    public List<Jogador> getAllJogadores() {
        return jogadorRepository.findAll();
    }

    public Jogador getJogadorById(UUID id) {
        return jogadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jogador não encontrado com ID: " + id));
    }

    public void deleteJogador(UUID id) {
        if (!jogadorRepository.existsById(id)) {
            throw new RuntimeException("Jogador não encontrado com ID: " + id);
        }

        jogadorRepository.deleteById(id);
    }

    public List<Jogador> findJogadoresByNome(String nome) {
        return jogadorRepository.findByNomeContainingIgnoreCase(nome);
    }

}
