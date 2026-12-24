package com.travel.belatur.passeio;

import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.travel.belatur.passeio.dto.PasseioRequest;
import com.travel.belatur.passeio.dto.PasseioResponse;

@Service
public class PasseioService {
    private final PasseioRepository repository;

    public PasseioService(PasseioRepository repository) {
        this.repository = repository;
    }

    public PasseioResponse criarPasseio(PasseioRequest request) {
        Passeio passeio = new Passeio(request.titulo(), request.descricao(), request.destino(), request.data(),
                request.preco());
        return PasseioResponse.de(repository.save(passeio));

    }

    public Page<PasseioResponse> listar(Boolean realizados, Pageable pageable) {
        LocalDate hoje = LocalDate.now();
        Page<Passeio> pagina;
        if (Boolean.TRUE.equals(realizados)) {
            pagina = repository.findByDataBefore(hoje, pageable);
        } else if (Boolean.FALSE.equals(realizados)) {
            pagina = repository.findByDataGreaterThanEqual(hoje, pageable);
        } else {
            pagina = repository.findAll(pageable);
        }
        return pagina.map(PasseioResponse::de);
    }

    public PasseioResponse buscar(Long id) {
        return PasseioResponse.de(buscarEntidade(id));
    }

    @Transactional
    public PasseioResponse atualizar(Long id, PasseioRequest request) {
        Passeio passeio = buscarEntidade(id);
        passeio.atualizarPasseio(request.titulo(), request.descricao(), request.destino(), request.data(),
                request.preco());
        return PasseioResponse.de(passeio);
    }

    public void apagar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Passeio " + id + " não existe.");
        } else {
            repository.deleteById(id);
        }
    }

    private Passeio buscarEntidade(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Passeio " + id + " não encontrado."));
    }
}