package br.com.junges.supermarket.dtos;

import java.math.BigDecimal;

import br.com.junges.supermarket.entities.Person;

public record DiscountContext(
    Person person,
    BigDecimal value
) {}
