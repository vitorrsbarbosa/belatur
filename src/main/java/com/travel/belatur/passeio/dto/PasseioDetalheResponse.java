package com.travel.belatur.passeio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.travel.belatur.foto.dto.FotoResponse;
import com.travel.belatur.passeio.Passeio;

public record PasseioDetalheResponse(Long id, String titulo, String descricao, String destino, LocalDate data,
        BigDecimal preco, List<FotoResponse> fotos) {
                public static PasseioDetalheResponse de(Passeio passeio, List<FotoResponse> fotos){
                        return new PasseioDetalheResponse(passeio.getId(), passeio.getTitulo(), passeio.getDescricao(), passeio.getDestino(), passeio.getData(), passeio.getPreco(), fotos);
                }
}
