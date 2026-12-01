package com.example.flakyfilo.products.service;

import com.example.flakyfilo.products.dto.ProductActiveRequest;
import com.example.flakyfilo.products.dto.ProductCreateRequest;
import com.example.flakyfilo.products.dto.ProductResponse;
import com.example.flakyfilo.products.dto.ProductUpdateRequest;
import com.example.flakyfilo.products.entity.Product;
import com.example.flakyfilo.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<ProductResponse> getProducts(Boolean active) {
        List<Product> list = active == null ? productRepository.findAll() : productRepository.findAllByActive(active);

        return list.stream().map(prod -> new ProductResponse(prod.getId(), prod.getName(), prod.isActive())).toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse getProduct(Long id) {
        Product prod = productRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return new ProductResponse(prod.getId(), prod.getName(), prod.isActive());
    }

    @Transactional
    public Long createProduct(ProductCreateRequest request) {
        if (productRepository.existsByName(request.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "상품명 중복");
        }

        return productRepository.save(new Product(request.name())).getId();
    }

    @Transactional
    public ProductResponse updateProduct (Long id, ProductUpdateRequest request) {

        Product prod = productRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if(productRepository.existsByNameAndIdNot(request.name(), id)) throw new ResponseStatusException(HttpStatus.CONFLICT);

        prod.changeName(request.name());

        return new ProductResponse(prod.getId(), prod.getName(), prod.isActive());
    }

    @Transactional
    public ProductResponse updateProductActive (Long id, ProductActiveRequest request) {
        Product prod = productRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        prod.changeActive(request.active());

        return new ProductResponse(prod.getId(), prod.getName(), prod.isActive());
    }
}
