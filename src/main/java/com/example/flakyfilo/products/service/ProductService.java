package com.example.flakyfilo.products.service;

import com.example.flakyfilo.products.dto.ProductCreateRequest;
import com.example.flakyfilo.products.entity.Product;
import com.example.flakyfilo.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public Long createProduct(ProductCreateRequest request) {
        if (productRepository.existsByName(request.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "상품명 중복");
        }

        return productRepository.save(new Product(request.name())).getId();
    }
}
