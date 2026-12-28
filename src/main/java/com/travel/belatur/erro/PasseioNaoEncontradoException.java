package com.travel.belatur.erro;

public class PasseioNaoEncontradoException extends RuntimeException {    
    public PasseioNaoEncontradoException(Long id){
        super("Passeio " + id + " não encontrado.");
    }
}
