package br.com.junges.supermarket.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductRequest (
    @NotBlank String name,
    @NotBlank String codBar,
    @NotNull BigDecimal amount,
    @NotNull BigDecimal price
){}
