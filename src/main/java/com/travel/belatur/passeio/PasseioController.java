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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Passeio")
@RestController
@RequestMapping("/api/passeios")
public class PasseioController {
    private final PasseioService service;

    public PasseioController(PasseioService service) {
        this.service = service;
    }

    @Operation(summary = "Criar passeio", description = "Cadastra um novo passeio e retorna o recurso criado com o cabeçalho Location.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Passeio criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
    })
    @PostMapping
    public ResponseEntity<PasseioResponse> criarPasseio(@Valid @RequestBody PasseioRequest request,
            UriComponentsBuilder uri) {
        PasseioResponse criado = service.criarPasseio(request);
        URI local = uri.path("/api/passeios/{id}").buildAndExpand(criado.id()).toUri();
        return ResponseEntity.created(local).body(criado);
    }

    @Operation(summary = "Listar passeios", description = "Lista os passeios de forma paginada, permitindo filtrar por passeios realizados ou pendentes.")
    @GetMapping
    public PagedModel<PasseioResponse> listar(@RequestParam(required = false) Boolean realizados,
            @ParameterObject @PageableDefault(size = 10, sort = "data", direction = Sort.Direction.DESC) Pageable pageable) {
        return new PagedModel<>(service.listar(realizados, pageable));
    }

    @Operation(summary = "Buscar passeio por ID", description = "Retorna os detalhes de um passeio específico a partir do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Passeio encontrado"),
            @ApiResponse(responseCode = "404", description = "Passeio não encontrado")
    })
    @GetMapping("/{id}")
    public PasseioDetalheResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @Operation(summary = "Atualizar passeio", description = "Atualiza os dados de um passeio existente a partir do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Passeio atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos na requisição"),
            @ApiResponse(responseCode = "404", description = "Passeio não encontrado")
    })
    @PutMapping("/{id}")
    public PasseioResponse atualizar(@PathVariable Long id, @Valid @RequestBody PasseioRequest request) {
        return service.atualizar(id, request);
    }

    @Operation(summary = "Apagar passeio", description = "Remove um passeio existente a partir do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Passeio removido com sucesso"),
            @ApiResponse(responseCode = "404", description = "Passeio não encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        service.apagar(id);
        return ResponseEntity.noContent().build();
    }
}
