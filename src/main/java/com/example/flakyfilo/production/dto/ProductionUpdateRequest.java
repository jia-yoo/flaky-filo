package com.example.flakyfilo.production.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ProductionUpdateRequest(@NotNull @Min(1) Integer quantity) {}