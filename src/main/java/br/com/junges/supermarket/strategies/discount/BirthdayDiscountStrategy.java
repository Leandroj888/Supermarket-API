package br.com.junges.supermarket.strategies.discount;

import java.math.BigDecimal;
import java.time.MonthDay;
import java.util.Objects;

import org.springframework.stereotype.Component;

import br.com.junges.supermarket.configurations.CustomerConfiguration;
import br.com.junges.supermarket.dtos.DiscountContext;
import br.com.junges.supermarket.interfaces.DiscountStrategy;

@Component
public class BirthdayDiscountStrategy implements DiscountStrategy {
    @Override
    public BigDecimal calculate(DiscountContext context) {
        return Objects.nonNull(context.person()) && MonthDay.from(context.person().getBirthDate()).equals(MonthDay.now()) ? 
                                context.value().multiply(CustomerConfiguration.PERCENT_DISCOUNT_BIRTHDAY).divide(new BigDecimal("100")) : 
                                BigDecimal.ZERO;
    }
    
}
