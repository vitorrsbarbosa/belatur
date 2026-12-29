package com.travel.belatur.passeio;

import java.net.URI;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.travel.belatur.passeio.dto.PasseioDetalheResponse;
import com.travel.belatur.passeio.dto.PasseioRequest;
import com.travel.belatur.passeio.dto.PasseioResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/passeios")
public class PasseioController {
    private final PasseioService service;

    public PasseioController(PasseioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PasseioResponse> criarPasseio(@Valid @RequestBody PasseioRequest request, UriComponentsBuilder uri) {
        PasseioResponse criado = service.criarPasseio(request);
        URI local = uri.path("/api/passeios/{id}").buildAndExpand(criado.id()).toUri();
        return ResponseEntity.created(local).body(criado);
    }

    @GetMapping
    public PagedModel<PasseioResponse> listar(@RequestParam(required = false) Boolean realizados,
            @ParameterObject @PageableDefault(size = 10, sort = "data", direction = Sort.Direction.DESC) Pageable pageable) {
        return new PagedModel<>(service.listar(realizados, pageable));
    }

    @GetMapping("/{id}")
    public PasseioDetalheResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public PasseioResponse atualizar(@PathVariable Long id, @Valid @RequestBody PasseioRequest request) {
        return service.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        service.apagar(id);
        return ResponseEntity.noContent().build();
    }
}
