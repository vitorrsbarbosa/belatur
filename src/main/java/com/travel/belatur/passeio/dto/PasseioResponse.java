package com.travel.belatur.passeio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.travel.belatur.passeio.Passeio;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados resumidos de um passeio")
public record PasseioResponse(
        @Schema(description = "Identificador único do passeio", example = "1") Long id,
        @Schema(description = "Título do passeio", example = "City Tour Histórico em Paraty") String titulo,
        @Schema(description = "Descrição detalhada do passeio", example = "Caminhada guiada pelo centro histórico com visita à Igreja de Santa Rita.") String descricao,
        @Schema(description = "Destino do passeio", example = "Paraty - RJ") String destino,
        @Schema(description = "Data de realização do passeio", example = "2027-03-10") LocalDate data,
        @Schema(description = "Preço do passeio em reais", example = "180.00") BigDecimal preco) {
    public static PasseioResponse de(Passeio passeio) {
        return new PasseioResponse(
                passeio.getId(),
                passeio.getTitulo(),
                passeio.getDescricao(),
                passeio.getDestino(),
                passeio.getData(),
                passeio.getPreco());
    }
}