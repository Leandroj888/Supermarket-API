package br.com.junges.supermarket.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.junges.supermarket.dtos.DiscountContext;
import br.com.junges.supermarket.dtos.SaleRequest;
import br.com.junges.supermarket.dtos.SaleResponse;
import br.com.junges.supermarket.entities.Sale;
import br.com.junges.supermarket.entities.SaleItem;
import br.com.junges.supermarket.exceptions.RecordNotFoundException;
import br.com.junges.supermarket.interfaces.DiscountStrategy;
import br.com.junges.supermarket.mappers.SaleMapper;
import br.com.junges.supermarket.repositories.SaleRepository;

@Service
public class SaleService {
    /* Orientação do próprio java para usar no lugar de @Autowired */
    private final SaleRepository repository;
    private final ProductService productService;
    private final PersonService personService;
    private final List<DiscountStrategy> discountStrategies;


    SaleService(List<DiscountStrategy> discountStrategies, PersonService personService, ProductService productService, SaleRepository repository) {
        this.discountStrategies = discountStrategies;
        this.personService = personService;
        this.productService = productService;
        this.repository = repository;
    }


    @Transactional
    public SaleResponse create(SaleRequest request){

        var sale = new Sale();

        request.saleItem().forEach(item -> {
            var product = productService.findProduct(item.product());
            product.setAmount(product.getAmount().subtract(item.amount()));
            productService.update(product);

            sale.addItem(product, item.amount());
        });

        var customer = Objects.isNull(request.customer()) ? null : personService.findPerson(request.customer());
        var totalPrice = sale.getSaleItem().stream().map(SaleItem::getTotalPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        var context = new DiscountContext(customer, totalPrice);
        var discount = discountStrategies.stream()
                            .map(strategy -> strategy.calculate(context))
                            .reduce(BigDecimal.ZERO, BigDecimal::add)
                            .min(totalPrice);

        sale.setCustomer(customer); 
        sale.setDiscount(discount);
        sale.setTotalPrice(totalPrice.subtract(discount));

        return SaleMapper.toResponse(repository.save(sale));
    } 

    @Transactional(readOnly = true)
    public List<SaleResponse> findAll() {
        return StreamSupport.stream(repository.findAll().spliterator(), false)
                                .map(SaleMapper::toResponse)
                                .toList();
    }

    @Transactional(readOnly = true)
    public SaleResponse findById(UUID id) {
        return SaleMapper.toResponse(findSale(id));
    }

    private Sale findSale(UUID id) {
        return repository.findById(id).orElseThrow(() -> new RecordNotFoundException(String.format("Sale not found %s", id)));
    }
}
