package com.travel.belatur.foto.dto;

import com.travel.belatur.foto.Foto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados de uma foto associada a um passeio")
public record FotoResponse(
        @Schema(description = "Identificador único da foto", example = "10") Long id,
        @Schema(description = "URL da imagem", example = "https://exemplo.com/fotos/paraty-centro.jpg") String url,
        @Schema(description = "Legenda da foto", example = "Rua do Fogo no centro histórico de Paraty") String legenda,
        @Schema(description = "Ordem de exibição da foto na galeria", example = "2") Integer ordem) {
    public static FotoResponse de(Foto foto) {
        return new FotoResponse(
                foto.getId(),
                foto.getUrl(),
                foto.getLegenda(),
                foto.getOrdem());
    }
}
