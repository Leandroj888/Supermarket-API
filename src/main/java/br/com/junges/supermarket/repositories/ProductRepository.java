package br.com.junges.supermarket.repositories;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

import br.com.junges.supermarket.entities.Product;

public interface ProductRepository extends CrudRepository<Product, UUID> {
}
