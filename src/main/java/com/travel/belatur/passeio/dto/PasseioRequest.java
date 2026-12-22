package com.travel.belatur.passeio.dto;

public record PasseioRequest(
        String titulo,
        String descricao,
        String destino,
        java.time.LocalDate data,
        java.math.BigDecimal preco) {}