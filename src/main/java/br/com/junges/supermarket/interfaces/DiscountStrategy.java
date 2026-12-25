package br.com.junges.supermarket.interfaces;

import java.math.BigDecimal;

import br.com.junges.supermarket.dtos.DiscountContext;
public interface DiscountStrategy {
    BigDecimal calculate(DiscountContext context);
}
