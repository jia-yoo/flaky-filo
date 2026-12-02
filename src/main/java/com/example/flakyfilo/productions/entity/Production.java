package com.example.flakyfilo.productions.entity;

import com.example.flakyfilo.products.entity.Product;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(
        name = "production",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_production_product_date",
                columnNames = {"product_id", "production_date"}
        )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Production {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "production_date", nullable = false)
    private LocalDate productionDate;

    @Column(nullable = false)
    private int quantity;

    public Production(Product product, LocalDate productionDate, int quantity) {
        this.product = product;
        this.productionDate = productionDate;
        this.quantity = quantity;
    }

    public void updateQuantity(int quantity) {
        this.quantity = quantity;
    }
}