package com.example.conexao_banco.repositories;

import com.example.conexao_banco.models.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JogadorRepository extends JpaRepository<Jogador, UUID> {
    List<Jogador> findByNomeContainingIgnoreCase(String nome);
}
