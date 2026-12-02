package com.example.flakyfilo.sale.dto;

import com.example.flakyfilo.sale.enums.SaleChannel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record SaleCreateRequest(
        @NotNull @Min(1) Long productId,
        @NotNull LocalDate saleDate,
        @NotNull SaleChannel channel,
        @NotNull @Min(1) Integer quantity,
        @NotNull @Min(0) Long salesAmount
) {
}