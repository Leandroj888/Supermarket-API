package br.com.junges.supermarket.mappers;

import java.util.stream.StreamSupport;

import br.com.junges.supermarket.dtos.SaleResponse;
import br.com.junges.supermarket.entities.Sale;

public class SaleMapper {
    private SaleMapper(){
    }

    public static SaleResponse toResponse(Sale sale) {
        return new SaleResponse(
            sale.getId(),
            StreamSupport.stream(sale.getSaleItem().spliterator(), false).map(i -> SaleItemMapper.toResponse(i)).toList(),
            PersonMapper.toResponse(sale.getCustomer()),
            sale.getDiscount(),
            sale.getTotalPrice(),
            sale.getDate()
        );
    }

}
