package com.travel.belatur.passeio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PasseioRequest(
        @NotBlank @Size(max = 100) String titulo,
        @Size(max = 1_000) String descricao,
        @NotBlank String destino,
        @NotNull LocalDate data,
        @NotNull @Positive BigDecimal preco) {}