package br.com.junges.supermarket.dtos;

import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.NotEmpty;

public record SaleRequest (
    @NotEmpty List<SaleItemRequest> saleItem, 
    UUID customer
){}
