package com.travel.belatur.passeio;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PasseioRepository extends JpaRepository<Passeio, Long> {
    Page<Passeio> findByDataBefore(LocalDate data, Pageable pageable);

    Page<Passeio> findByDataGreaterThanEqual(LocalDate data, Pageable pageable);
}
