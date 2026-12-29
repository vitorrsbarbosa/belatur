package com.travel.belatur.passeio;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.travel.belatur.foto.Foto;

import jakarta.persistence.*;

@Entity
@Table(name = "passeio")
public class Passeio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titulo;
    @Column(length = 2000)
    private String descricao;
    @Column(nullable = false)
    private String destino;
    @Column(nullable = false)
    private LocalDate data;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    @OneToMany(mappedBy = "passeio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Foto> fotos = new ArrayList<>();

    protected Passeio() {
    }

    public Passeio(String titulo, String descricao, String destino, LocalDate data, BigDecimal preco) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.destino = destino;
        this.data = data;
        this.preco = preco;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public List<Foto> getFotos() {
        return fotos;
    }

    public void setFotos(List<Foto> fotos) {
        this.fotos = fotos;
    }

    public void atualizarPasseio(String titulo, String descricao, String destino, LocalDate data, BigDecimal preco) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.destino = destino;
        this.data = data;
        this.preco = preco;
    }
}
