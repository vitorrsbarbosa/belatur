package com.travel.belatur.erro;

public class FotoNaoEncontradaException extends RuntimeException {    
    public FotoNaoEncontradaException(Long id){
        super("Foto " + id + " não encontrada.");
    }
}
