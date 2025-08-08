package com.example.Back.DTO;

import lombok.Data;

@Data
public class RegistroRequest {
    private String nomeCompleto;
    private String email;
    private String senha;
}