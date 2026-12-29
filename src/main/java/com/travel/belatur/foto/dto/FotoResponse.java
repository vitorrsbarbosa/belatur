package com.travel.belatur.foto.dto;

import com.travel.belatur.foto.Foto;

public record FotoResponse(
        Long id,
        String url,
        String legenda,
        Integer ordem) {
    public static FotoResponse de(Foto foto) {
        return new FotoResponse(
                foto.getId(),
                foto.getUrl(),
                foto.getLegenda(),
                foto.getOrdem());
    }
}
