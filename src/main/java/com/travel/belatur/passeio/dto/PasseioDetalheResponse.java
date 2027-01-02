package com.travel.belatur.passeio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.travel.belatur.foto.dto.FotoResponse;
import com.travel.belatur.passeio.Passeio;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados detalhados de um passeio, incluindo suas fotos")
public record PasseioDetalheResponse(
        @Schema(description = "Identificador único do passeio", example = "2") Long id,
        @Schema(description = "Título do passeio", example = "Trilha da Pedra da Gávea") String titulo,
        @Schema(description = "Descrição detalhada do passeio", example = "Trilha guiada com vista panorâmica da cidade e parada para descanso no platô.") String descricao,
        @Schema(description = "Destino do passeio", example = "Rio de Janeiro - RJ") String destino,
        @Schema(description = "Data de realização do passeio", example = "2027-04-22") LocalDate data,
        @Schema(description = "Preço do passeio em reais", example = "320.00") BigDecimal preco,
        @Schema(description = "Lista de fotos associadas ao passeio") List<FotoResponse> fotos) {
                public static PasseioDetalheResponse de(Passeio passeio, List<FotoResponse> fotos){
                        return new PasseioDetalheResponse(passeio.getId(), passeio.getTitulo(), passeio.getDescricao(), passeio.getDestino(), passeio.getData(), passeio.getPreco(), fotos);
                }
}
