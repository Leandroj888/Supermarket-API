package br.com.junges.supermarket.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductResponse(
    UUID id,
    String name,
    String codBar,
    BigDecimal amount,
    BigDecimal price
){}
