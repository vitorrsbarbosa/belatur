package com.travel.belatur.foto;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FotoRepository extends JpaRepository<Foto,Long>{
    List<Foto> findByPasseioIdOrderByOrdemAsc(Long passeioId);    
}
