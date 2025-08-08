package com.example.Back.Repository;

import com.example.Back.Entity.Componente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ComponenteRepository extends JpaRepository<Componente, Long> {
    Optional<Componente> findByCodigoPatrimonio(String codigoPatrimonio);

    List<Componente> findByQuantidadeLessThan(int quantidade);

    @Query("SELECT c FROM Componente c WHERE c.localizacao.id = :localizacaoId")
    List<Componente> findByLocalizacaoId(Integer localizacaoId);

    @Query("SELECT c FROM Componente c WHERE c.categoria.id = :categoriaId")
    List<Componente> findByCategoriaId(Integer categoriaId);
}