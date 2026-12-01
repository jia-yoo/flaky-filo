package com.example.flakyfilo.products.repository;

import com.example.flakyfilo.products.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);

    List<Product> findAllByActive(boolean active);
}
