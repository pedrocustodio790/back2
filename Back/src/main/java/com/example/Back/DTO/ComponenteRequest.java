package com.example.Back.DTO;

import lombok.Data;

@Data
public class ComponenteRequest {
    private String nome;
    private String codigoPatrimonio;
    private Integer quantidade;
    private Integer localizacaoId;
    private Integer categoriaId;
    private String observacoes;
}