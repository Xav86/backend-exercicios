package com.example.conexao_banco.controllers;

import com.example.conexao_banco.models.Jogador;
import com.example.conexao_banco.services.JogadorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/jogador")
public class JogadorController {
    private JogadorService jogadorService;

    public JogadorController(JogadorService jogadorService) {
        this.jogadorService = jogadorService;
    }

    @PostMapping
    public Jogador saveJogador(@RequestBody Jogador jogador) {
        return jogadorService.saveJogador(jogador.getNome(), jogador.getSobrenome(), jogador.getPosicao());
    }

    @GetMapping
    public List<Jogador> getAllJogador() {
        return jogadorService.getAllJogadores();
    }

    @GetMapping("/{id}")
    public Jogador getJogadorById(@PathVariable UUID id) {
        return jogadorService.getJogadorById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteJogador(@PathVariable UUID id) {
        jogadorService.deleteJogador(id);
    }

    @GetMapping("/search")
    public List<Jogador> searchJogadorByNome(@RequestParam String nome) {
        return jogadorService.findJogadoresByNome(nome);
    }
}