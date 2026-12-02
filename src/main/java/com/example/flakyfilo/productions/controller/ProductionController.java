package com.example.flakyfilo.productions.controller;

import com.example.flakyfilo.productions.dto.ProductionCreateRequest;
import com.example.flakyfilo.productions.dto.ProductionResponse;
import com.example.flakyfilo.productions.dto.ProductionUpdateRequest;
import com.example.flakyfilo.productions.service.ProductionService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/productions")
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductionController {

    private final ProductionService productionService;

    @GetMapping
    public ResponseEntity<List<ProductionResponse>> findAllByProductionDate(@RequestParam LocalDate date) {
        return ResponseEntity.ok(productionService.findAllByProductionDate(date));
    }

    @PostMapping
    public ResponseEntity<ProductionResponse> createProduction(@Valid @RequestBody ProductionCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productionService.createProduction(request));
    }

    @PatchMapping("/{id}/quantity")
    public ResponseEntity<ProductionResponse> updateQuantity (@PathVariable long id, @Valid @RequestBody ProductionUpdateRequest request) {

        return ResponseEntity.ok(productionService.updateQuantity(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduction (@PathVariable long id) {
        productionService.deleteProduction(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
