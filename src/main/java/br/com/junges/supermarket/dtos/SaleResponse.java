package br.com.junges.supermarket.dtos;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record SaleResponse (
    UUID id,
    List<SaleItemResponse> saleItem, 
    PersonResponse customer, 
    BigDecimal discount, 
    BigDecimal totalPrice, 
    OffsetDateTime date
){}
