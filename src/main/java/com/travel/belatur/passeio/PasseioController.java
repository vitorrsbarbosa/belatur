package com.travel.belatur.passeio;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.travel.belatur.passeio.dto.PasseioRequest;
import com.travel.belatur.passeio.dto.PasseioResponse;

@RestController
@RequestMapping("/api/passeios")
public class PasseioController {
    private final PasseioService service;

    public PasseioController(PasseioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PasseioResponse> criarPasseio(@RequestBody PasseioRequest request, UriComponentsBuilder uri) {
        PasseioResponse criado = service.criarPasseio(request);
        URI local = uri.path("/api/passeios/{id}").buildAndExpand(criado.id()).toUri();
        return ResponseEntity.created(local).body(criado);
        
    }

    @GetMapping
    public List<PasseioResponse> listarPasseios(){
        return service.listarPasseios();
    }
}
