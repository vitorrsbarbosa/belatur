package com.travel.belatur.foto;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.travel.belatur.erro.FotoNaoEncontradaException;
import com.travel.belatur.erro.PasseioNaoEncontradoException;
import com.travel.belatur.foto.dto.FotoRequest;
import com.travel.belatur.foto.dto.FotoResponse;
import com.travel.belatur.passeio.Passeio;
import com.travel.belatur.passeio.PasseioRepository;

@Service
public class FotoService {
    private final FotoRepository fotoRepository;
    private final PasseioRepository passeioRepository;

    public FotoService(FotoRepository fotoRepository, PasseioRepository passeioRepository) {
        this.fotoRepository = fotoRepository;
        this.passeioRepository = passeioRepository;
    }

    public FotoResponse adicionarFoto(Long passeioId, FotoRequest request) {
        Passeio passeio = passeioRepository.findById(passeioId)
                .orElseThrow(() -> new PasseioNaoEncontradoException(passeioId));
        Foto foto = new Foto(request.url(), request.legenda(), request.ordem(), passeio);
        return FotoResponse.de(fotoRepository.save(foto));
    }

    public List<FotoResponse> listarFotosPorPasseio(Long passeioId) {
        List<Foto> listaDeFotos = buscarListaDeFotos(passeioId);
        List<FotoResponse> listaDeFotosResponse = new ArrayList<>();
        for (Foto foto : listaDeFotos) {
            listaDeFotosResponse.add(FotoResponse.de(foto));
        }
        return listaDeFotosResponse;
    }

    public FotoResponse buscarFoto(Long passeioId, Long fotoId) {
        Foto foto = buscarFotoDoPasseio(passeioId, fotoId);
        return FotoResponse.de(foto);
    }

    @Transactional
    public FotoResponse atualizarFoto(Long passeioId, Long fotoId, FotoRequest request) {
        Foto foto = buscarFotoDoPasseio(passeioId, fotoId);
        foto.atualizarFoto(request.url(), request.legenda(), request.ordem());
        return FotoResponse.de(foto);
    }

    public void apagar(Long passeioId, Long fotoId) {
        Foto foto = buscarFotoDoPasseio(passeioId, fotoId);
        fotoRepository.delete(foto);
    }

    private Foto buscarFoto(Long fotoId) {
        return fotoRepository.findById(fotoId).orElseThrow(() -> new FotoNaoEncontradaException(fotoId));
    }

    private Foto buscarFotoDoPasseio(Long passeioId, Long fotoId) {
        Foto foto = buscarFoto(fotoId);
        if (!foto.getPasseio().getId().equals(passeioId)) {
            throw new FotoNaoEncontradaException(fotoId);
        }
        return foto;
    }

    private List<Foto> buscarListaDeFotos(Long passeioId) {
        if (!passeioRepository.existsById(passeioId)) {
            throw new PasseioNaoEncontradoException(passeioId);
        } else {
            return fotoRepository.findByPasseioIdOrderByOrdemAsc(passeioId).stream().toList();
        }
    }

}
