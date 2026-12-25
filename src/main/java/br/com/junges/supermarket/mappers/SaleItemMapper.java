package br.com.junges.supermarket.mappers;

import br.com.junges.supermarket.dtos.SaleItemResponse;
import br.com.junges.supermarket.entities.SaleItem;

public class SaleItemMapper {

    public static SaleItemResponse toResponse(SaleItem saleItem) {
        return new SaleItemResponse(
            saleItem.getId(),
            ProductMapper.toResponse(saleItem.getProduct()),
            saleItem.getUnitPrice(), 
            saleItem.getAmount(), 
            saleItem.getTotalPrice()
        );
    }

}
