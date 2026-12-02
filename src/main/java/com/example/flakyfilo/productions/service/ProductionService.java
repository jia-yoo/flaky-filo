package com.example.flakyfilo.productions.service;

import com.example.flakyfilo.productions.dto.ProductionCreateRequest;
import com.example.flakyfilo.productions.dto.ProductionResponse;
import com.example.flakyfilo.productions.dto.ProductionUpdateRequest;
import com.example.flakyfilo.productions.entity.Production;
import com.example.flakyfilo.productions.repository.ProductionRepository;
import com.example.flakyfilo.products.entity.Product;
import com.example.flakyfilo.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductionService {

    private final ProductionRepository productionRepository;
    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<ProductionResponse> findAllByProductionDate (LocalDate date) {
        List<Production> list = productionRepository.findAllByProductionDate(date);

        return list.stream().map(this::toResponse).toList();
    }

    @Transactional
    public ProductionResponse createProduction(ProductionCreateRequest request) {

        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (!product.isActive()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }

        if (productionRepository.existsByProductIdAndProductionDate(
                request.productId(), request.productionDate())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }

        Production production = productionRepository.save(
                new Production(product, request.productionDate(), request.quantity())
        );

        return toResponse(production);
    }

    @Transactional
    public ProductionResponse updateQuantity (Long id, ProductionUpdateRequest request) {
        Production production = productionRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        production.updateQuantity(request.quantity());

        return toResponse(production);
    }

    @Transactional
    public void deleteProduction (Long id){
        Production production = productionRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        productionRepository.delete(production);
    }

    private ProductionResponse toResponse(Production production) {
        return new ProductionResponse(
                production.getId(),
                production.getProduct().getId(),
                production.getProduct().getName(),
                production.getProductionDate(),
                production.getQuantity()
        );
    }
}
