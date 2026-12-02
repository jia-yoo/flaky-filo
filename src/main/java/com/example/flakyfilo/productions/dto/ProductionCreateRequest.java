package com.example.flakyfilo.productions.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ProductionCreateRequest(
        @NotNull @Min(1) Long productId,
        @NotNull LocalDate productionDate,
        @NotNull @Min(1) Integer quantity
) {}