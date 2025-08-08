package com.example.Back.Repository;
import com.example.Back.Entity.Localizacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LocalizacaoRepository extends JpaRepository<Localizacao, Integer> {
    Optional<Localizacao> findByNome(String nome);
}