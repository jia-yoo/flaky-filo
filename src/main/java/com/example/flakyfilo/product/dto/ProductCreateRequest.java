package com.example.flakyfilo.product.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductCreateRequest (@NotBlank String name) {}
