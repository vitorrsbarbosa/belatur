package com.travel.belatur.passeio.dto;

import com.travel.belatur.passeio.Passeio;

public record PasseioResponse(
        Long id,
        String titulo,
        String descricao,
        String destino,
        java.time.LocalDate data,
        java.math.BigDecimal preco
) {
    public static PasseioResponse de(Passeio passeio){
        return new PasseioResponse(
                passeio.getId(),
                passeio.getTitulo(),
                passeio.getDescricao(),
                passeio.getDestino(),
                passeio.getData(),
                passeio.getPreco()
        );
    }
}