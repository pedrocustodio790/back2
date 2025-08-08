package com.example.Back.DTO;

import lombok.Data;

@Data
public class MovimentacaoRequest {
    private Long componenteId;
    private String tipo; // "ENTRADA" ou "SAIDA"
    private Integer quantidade;
    private String observacao;
}