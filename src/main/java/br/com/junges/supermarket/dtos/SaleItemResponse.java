package br.com.junges.supermarket.dtos;

import java.math.BigDecimal;
import java.util.UUID;


public record SaleItemResponse(
    UUID id,
    ProductResponse product, 
    BigDecimal unitPrice, 
    BigDecimal amount, 
    BigDecimal totalPrice
) {}
