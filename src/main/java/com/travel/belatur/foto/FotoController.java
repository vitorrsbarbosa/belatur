package com.travel.belatur.foto;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.travel.belatur.foto.dto.FotoRequest;
import com.travel.belatur.foto.dto.FotoResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/passeios/{passeioId}/fotos")
public class FotoController {
    private final FotoService fotoService;

    public FotoController(FotoService fotoService) {
        this.fotoService = fotoService;
    }

    @PostMapping
    public ResponseEntity<FotoResponse> cadastrarFoto(@PathVariable Long passeioId, @Valid @RequestBody FotoRequest request, UriComponentsBuilder uri){
        FotoResponse cadastrada = fotoService.adicionarFoto(passeioId, request);
        URI local = uri.path("/api/passeios/{passeioId}/fotos/{fotoId}").buildAndExpand(passeioId, cadastrada.id()).toUri();
        return ResponseEntity.created(local).body(cadastrada);
    }

    @GetMapping
    public List<FotoResponse> listarFotosPorPasseio(@PathVariable Long passeioId) {
        return fotoService.listarFotosPorPasseio(passeioId);
    }

    @GetMapping("/{fotoId}")
    public FotoResponse buscarFoto(@PathVariable Long passeioId, @PathVariable Long fotoId) {
        return fotoService.buscarFoto(passeioId, fotoId);
    }

    @PutMapping("/{fotoId}")
    public FotoResponse atualizarFoto(@PathVariable Long passeioId, @PathVariable Long fotoId, @Valid @RequestBody FotoRequest request) {
        return fotoService.atualizarFoto(passeioId,fotoId,request);
    }

    @DeleteMapping("/{fotoId}")
    public ResponseEntity<Void> apagarFoto(@PathVariable Long passeioId, @PathVariable Long fotoId){
        fotoService.apagar(passeioId, fotoId);
        return ResponseEntity.noContent().build();
    }

}
