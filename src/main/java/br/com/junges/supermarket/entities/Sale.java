package br.com.junges.supermarket.entities;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;

@Entity
public class Sale {
    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToMany(
        mappedBy = "sale",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private Set<SaleItem> saleItem = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", referencedColumnName = "id")
    private Person customer;

    @NotNull
    private BigDecimal discount;

    @NotNull
    private BigDecimal totalPrice;

    @NotNull
    private OffsetDateTime date = OffsetDateTime.now();

    public Sale() {
    }

    public void addItem(Product product, BigDecimal amount) {
        saleItem.add(new SaleItem(this, product, amount));
    }

    public UUID getId() {
        return this.id;
    }

    public Set<SaleItem> getSaleItem() {
        return this.saleItem;
    }

    public void setSaleItem(Set<SaleItem> saleItem) {
        this.saleItem = saleItem;
    }

    public Person getCustomer() {
        return this.customer;
    }

    public void setCustomer(Person customer) {
        this.customer = customer;
    }

    public BigDecimal getDiscount() {
        return this.discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getTotalPrice() {
        return this.totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public OffsetDateTime getDate() {
        return this.date;
    }

}
