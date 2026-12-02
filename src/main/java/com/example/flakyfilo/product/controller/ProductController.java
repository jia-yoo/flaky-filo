package com.example.flakyfilo.product.controller;

import com.example.flakyfilo.product.dto.ProductActiveRequest;
import com.example.flakyfilo.product.dto.ProductCreateRequest;
import com.example.flakyfilo.product.dto.ProductResponse;
import com.example.flakyfilo.product.dto.ProductUpdateRequest;
import com.example.flakyfilo.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable long id) {
        return ResponseEntity.ok(productService.getProduct(id));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getProducts(@RequestParam(required = false) Boolean active) {
        return ResponseEntity.ok(productService.getProducts(active));
    }

    @PostMapping
    public ResponseEntity<Long> createProduct(@RequestBody @Valid ProductCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(request));
    }

    @PatchMapping("/{id}")
    public	ResponseEntity<ProductResponse> updateProduct (@PathVariable long id, @Valid @RequestBody ProductUpdateRequest request) {

        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    @PatchMapping("/{id}/active")
    public	ResponseEntity<ProductResponse> updateProductActive (@PathVariable long id, @Valid @RequestBody ProductActiveRequest request) {

        return ResponseEntity.ok(productService.updateProductActive(id, request));
    }
}
