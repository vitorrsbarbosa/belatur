package com.travel.belatur.passeio;

import java.util.List;

import org.springframework.stereotype.Service;

import com.travel.belatur.passeio.dto.PasseioRequest;
import com.travel.belatur.passeio.dto.PasseioResponse;

@Service
public class PasseioService {
    private final PasseioRepository repository;

    public PasseioService(PasseioRepository repository){
        this.repository = repository;
    }

    public PasseioResponse criarPasseio(PasseioRequest request) {
        Passeio passeio = new Passeio(request.titulo(), request.descricao(), request.destino(), request.data(),
                request.preco());
        return PasseioResponse.de(repository.save(passeio));

    }

    public List<PasseioResponse> listarPasseios() {
        return repository.findAll().stream().map(PasseioResponse::de).toList();
    }

}