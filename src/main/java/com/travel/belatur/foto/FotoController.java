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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Fotos dos passeios")
@RestController
@RequestMapping("/api/passeios/{passeioId}/fotos")
public class FotoController {
    private final FotoService fotoService;

    public FotoController(FotoService fotoService) {
        this.fotoService = fotoService;
    }

    @Operation(summary = "Cadastrar foto", description = "Adiciona uma nova foto a um passeio e retorna o recurso criado com o cabeçalho Location.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Foto cadastrada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos na requisição"),
            @ApiResponse(responseCode = "404", description = "Passeio não encontrado")
    })
    @PostMapping
    public ResponseEntity<FotoResponse> cadastrarFoto(@PathVariable Long passeioId,
            @Valid @RequestBody FotoRequest request, UriComponentsBuilder uri) {
        FotoResponse cadastrada = fotoService.adicionarFoto(passeioId, request);
        URI local = uri.path("/api/passeios/{passeioId}/fotos/{fotoId}").buildAndExpand(passeioId, cadastrada.id())
                .toUri();
        return ResponseEntity.created(local).body(cadastrada);
    }

    @Operation(summary = "Listar fotos do passeio", description = "Lista todas as fotos associadas a um passeio específico.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Fotos listadas com sucesso"),
            @ApiResponse(responseCode = "404", description = "Passeio não encontrado")
    })
    @GetMapping
    public List<FotoResponse> listarFotosPorPasseio(@PathVariable Long passeioId) {
        return fotoService.listarFotosPorPasseio(passeioId);
    }

    @Operation(summary = "Buscar foto por ID", description = "Retorna os dados de uma foto específica pertencente ao passeio informado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Foto encontrada"),
            @ApiResponse(responseCode = "404", description = "Passeio ou foto não encontrada")
    })
    @GetMapping("/{fotoId}")
    public FotoResponse buscarFoto(@PathVariable Long passeioId, @PathVariable Long fotoId) {
        return fotoService.buscarFoto(passeioId, fotoId);
    }

    @Operation(summary = "Atualizar foto", description = "Atualiza os dados de uma foto existente pertencente ao passeio informado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Foto atualizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos na requisição"),
            @ApiResponse(responseCode = "404", description = "Passeio ou foto não encontrada")
    })
    @PutMapping("/{fotoId}")
    public FotoResponse atualizarFoto(@PathVariable Long passeioId, @PathVariable Long fotoId,
            @Valid @RequestBody FotoRequest request) {
        return fotoService.atualizarFoto(passeioId, fotoId, request);
    }

    @Operation(summary = "Apagar foto", description = "Remove uma foto específica pertencente ao passeio informado.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Foto removida com sucesso"),
            @ApiResponse(responseCode = "404", description = "Passeio ou foto não encontrada")
    })
    @DeleteMapping("/{fotoId}")
    public ResponseEntity<Void> apagarFoto(@PathVariable Long passeioId, @PathVariable Long fotoId) {
        fotoService.apagar(passeioId, fotoId);
        return ResponseEntity.noContent().build();
    }

}
