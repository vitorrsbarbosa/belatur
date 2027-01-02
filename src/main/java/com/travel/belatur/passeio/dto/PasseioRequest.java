package com.travel.belatur.passeio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados para criação ou atualização de um passeio")
public record PasseioRequest(
        @Schema(description = "Título do passeio", example = "Passeio de Escuna em Angra") @NotBlank @Size(max = 100) String titulo,
        @Schema(description = "Descrição detalhada do passeio", example = "Roteiro com paradas nas Ilhas Botinas e Lagoa Azul.") @Size(max = 1_000) String descricao,
        @Schema(description = "Destino do passeio", example = "Angra dos Reis - RJ") @NotBlank String destino,
        @Schema(description = "Data de realização do passeio", example = "2027-02-15") @NotNull LocalDate data,
        @Schema(description = "Preço do passeio em reais", example = "250.00") @NotNull @Positive BigDecimal preco) {}