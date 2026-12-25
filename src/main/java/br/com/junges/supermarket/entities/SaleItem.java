package br.com.junges.supermarket.entities;
import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;

@Entity
public class SaleItem {
    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name="sale_id", nullable=false)
    private Sale sale;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", referencedColumnName = "id", nullable=false)
    private Product product;

    @NotNull
    private BigDecimal unitPrice;

    @NotNull
    private BigDecimal amount;

    @NotNull
    private BigDecimal totalPrice;


    public SaleItem() {
    }

    public SaleItem(Sale sale, Product product, BigDecimal unitPrice, BigDecimal amount, BigDecimal totalPrice) {
        this.sale = sale;
        this.product = product;
        this.unitPrice = unitPrice;
        this.amount = amount;
        this.totalPrice = totalPrice;
    }

    public SaleItem(Sale sale,Product product, BigDecimal amount) {
        this.sale = sale;
        this.product = product;
        this.unitPrice = product.getPrice();
        this.amount = amount;
        this.totalPrice = this.unitPrice.multiply(amount);
    }


    public UUID getId() {
        return this.id;
    }

    public Sale getSale() {
        return this.sale;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }

    public Product getProduct() {
        return this.product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public BigDecimal getUnitPrice() {
        return this.unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getTotalPrice() {
        return this.totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

}
