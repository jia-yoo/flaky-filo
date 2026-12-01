package com.example.flakyfilo.products.dto;

import jakarta.validation.constraints.NotNull;

public record ProductActiveRequest(@NotNull Boolean active) {}
