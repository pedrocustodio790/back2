package com.example.Back.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MovimentacaoResponse {
    private Long id;
    private String componenteNome;
    private String tipo;
    private Integer quantidade;
    private String usuarioNome;
    private LocalDateTime dataMovimentacao;
    private String observacao;
}