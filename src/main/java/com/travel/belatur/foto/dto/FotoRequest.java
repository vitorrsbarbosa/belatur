package com.travel.belatur.foto.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados para cadastro ou atualização de uma foto do passeio")
public record FotoRequest(
        @Schema(description = "URL da imagem", example = "https://exemplo.com/fotos/angra-1.jpg") @NotBlank @Size(max = 1000) String url,
        @Schema(description = "Legenda da foto", example = "Vista da Lagoa Azul") String legenda,
        @Schema(description = "Ordem de exibição da foto na galeria", example = "1") @NotNull Integer ordem) {}
