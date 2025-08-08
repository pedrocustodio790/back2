package com.example.Back.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ComponenteResponse {
    private Long id;
    private String nome;
    private String codigoPatrimonio;
    private Integer quantidade;
    private String localizacaoNome;
    private String categoriaNome;
    private String observacoes;
    private LocalDateTime dataCadastro;
}