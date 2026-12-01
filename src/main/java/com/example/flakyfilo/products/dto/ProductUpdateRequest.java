package com.example.flakyfilo.products.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductUpdateRequest(@NotBlank String name) {}
