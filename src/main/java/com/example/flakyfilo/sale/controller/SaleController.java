package com.example.flakyfilo.sale.controller;


import com.example.flakyfilo.sale.enums.SaleChannel;
import com.example.flakyfilo.sale.dto.SaleCreateRequest;
import com.example.flakyfilo.sale.dto.SaleResponse;
import com.example.flakyfilo.sale.dto.SaleUpdateRequest;
import com.example.flakyfilo.sale.service.SaleService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/sale")
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public class SaleController {

    private final SaleService saleService;

    @GetMapping
    public ResponseEntity<List<SaleResponse>> getSales(
            @RequestParam LocalDate date,
            @RequestParam(required = false) SaleChannel channel) {

        return ResponseEntity.ok(saleService.getSales(date, channel));
    }

    @PostMapping
    public ResponseEntity<SaleResponse> createSale(@Valid @RequestBody SaleCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(saleService.createSale(request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SaleResponse> updateSale(@PathVariable Long id, @Valid @RequestBody SaleUpdateRequest request) {

        return ResponseEntity.ok(saleService.updateSale(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable Long id) {
        saleService.deleteSale(id);

        return ResponseEntity.noContent().build();
    }
}
