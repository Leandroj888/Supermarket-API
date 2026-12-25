package br.com.junges.supermarket.dtos;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record SaleItemRequest (
    @NotBlank UUID product, 
    @NotNull BigDecimal amount
){ }
