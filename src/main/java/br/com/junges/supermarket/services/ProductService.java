package br.com.junges.supermarket.services;

import java.util.List;
import java.util.UUID;
import java.util.stream.StreamSupport;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.junges.supermarket.dtos.ProductRequest;
import br.com.junges.supermarket.dtos.ProductResponse;
import br.com.junges.supermarket.entities.Product;
import br.com.junges.supermarket.exceptions.RecordNotFoundException;
import br.com.junges.supermarket.mappers.ProductMapper;
import br.com.junges.supermarket.repositories.ProductRepository;

@Service
public class ProductService {
    /* Orientação do próprio java para usar no lugar de @Autowired */
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ProductResponse create(ProductRequest request){
        return ProductMapper.toResponse(repository.save(ProductMapper.toEntity(request)));
    }

    @Transactional
    public ProductResponse update(UUID id, ProductRequest request){
        var product = findProduct(id);
        BeanUtils.copyProperties(request, product, "id");
        return ProductMapper.toResponse(repository.save(product));
    }

    @Transactional
    public void delete(UUID id){
        var Product = findProduct(id);
        repository.delete(Product);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll() {
        return StreamSupport.stream(repository.findAll().spliterator(), false)
                                .map(ProductMapper::toResponse)
                                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(UUID id) {
        return ProductMapper.toResponse(findProduct(id));
    }

    public Product findProduct(UUID id) {
        return repository.findById(id).orElseThrow(() -> new RecordNotFoundException(String.format("Product not found %s", id)));
    }

    public void update(Product product) {
        repository.save(product);
    }
}
