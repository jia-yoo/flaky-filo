package com.example.flakyfilo.productions.dto;

import java.time.LocalDate;

public record ProductionResponse(
        Long id,
        Long productId,
        String productName,
        LocalDate productionDate,
        int quantity
) {}