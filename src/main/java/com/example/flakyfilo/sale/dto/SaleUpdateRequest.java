package com.example.flakyfilo.sale.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record SaleUpdateRequest(
        @NotNull @Min(1) Integer quantity,
        @NotNull @Min(0) Long salesAmount
) {
}