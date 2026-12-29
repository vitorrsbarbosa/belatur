package com.travel.belatur.passeio;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.travel.belatur.erro.PasseioNaoEncontradoException;
import com.travel.belatur.foto.FotoService;
import com.travel.belatur.foto.dto.FotoResponse;
import com.travel.belatur.passeio.dto.PasseioDetalheResponse;
import com.travel.belatur.passeio.dto.PasseioRequest;
import com.travel.belatur.passeio.dto.PasseioResponse;

@Service
public class PasseioService {
    private final PasseioRepository repository;
    private final FotoService fotoService;

    public PasseioService(PasseioRepository repository, FotoService fotoService) {
        this.repository = repository;
        this.fotoService = fotoService;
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

    public PasseioDetalheResponse buscar(Long id) {
        Passeio passeio = buscarEntidade(id);
        List<FotoResponse> fotos = fotoService.listarFotosPorPasseio(id);
        return PasseioDetalheResponse.de(passeio, fotos);
    }

    @Transactional
    public PasseioResponse atualizar(Long id, PasseioRequest request) {
        Passeio passeio = buscarEntidade(id);
        passeio.atualizarPasseio(request.titulo(), request.descricao(), request.destino(), request.data(),
                request.preco());
        return PasseioResponse.de(passeio);
    }

    public void apagar(Long id) {
        Passeio passeio = buscarEntidade(id);
        repository.delete(passeio);
    }

    private Passeio buscarEntidade(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new PasseioNaoEncontradoException(id));
    }
}