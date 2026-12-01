package com.example.flakyfilo.products.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductCreateRequest (@NotBlank String name) {}
