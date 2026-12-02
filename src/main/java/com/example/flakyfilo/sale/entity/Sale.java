package com.example.flakyfilo.sale.entity;

import com.example.flakyfilo.sale.enums.SaleChannel;
import com.example.flakyfilo.product.entity.Product;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(
        name = "sale",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_sale_product_date_channel",
                        columnNames = {"product_id", "sale_date", "channel"}
                )
        }
)
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "sale_date", nullable = false)
    private LocalDate saleDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private SaleChannel channel;

    @Column(nullable = false)
    private int quantity;

    @Column(name = "sales_amount", nullable = false)
    private long salesAmount;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public Sale(Product product, LocalDate saleDate,
                SaleChannel channel, int quantity,
                long salesAmount) {
        this.product = product;
        this.saleDate = saleDate;
        this.channel = channel;
        this.quantity = quantity;
        this.salesAmount = salesAmount;
    }

    public void updateSale(int quantity, long salesAmount) {
        this.quantity = quantity;
        this.salesAmount = salesAmount;
    }

    @PrePersist
    private void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    private void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}