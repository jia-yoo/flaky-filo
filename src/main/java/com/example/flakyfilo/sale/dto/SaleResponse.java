package com.example.flakyfilo.sale.dto;

import com.example.flakyfilo.sale.enums.SaleChannel;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record SaleResponse(
        Long id,
        Long productId,
        String productName,
        LocalDate saleDate,
        SaleChannel channel,
        int quantity,
        long salesAmount,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}