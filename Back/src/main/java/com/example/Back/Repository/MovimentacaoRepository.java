package com.example.Back.Repository;
import com.example.Back.Entity.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {
    @Query("SELECT m FROM Movimentacao m ORDER BY m.dataMovimentacao DESC")
    List<Movimentacao> findTop10ByOrderByDataMovimentacaoDesc();

    @Query("SELECT m FROM Movimentacao m WHERE m.componente.id = :componenteId")
    List<Movimentacao> findByComponenteId(Long componenteId);
}