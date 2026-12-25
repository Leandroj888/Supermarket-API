package br.com.junges.supermarket.mappers;

import br.com.junges.supermarket.dtos.ProductRequest;
import br.com.junges.supermarket.dtos.ProductResponse;
import br.com.junges.supermarket.entities.Product;

public class ProductMapper {
    private ProductMapper(){
    }

    public static Product toEntity(ProductRequest request) {
        return new Product(request.name(), request.codBar(), request.amount(), request.price());
    }

    public static ProductResponse toResponse(Product product) {
        return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getCodBar(),
            product.getAmount(),
            product.getPrice()
        );
    }

}
