package com.travel.belatur.foto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record FotoRequest(@NotBlank @Size(max = 1000) String url, String legenda, @NotNull Integer ordem) {}
