package com.example.gamestore.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record GameDto(
        Long id,
        @NotBlank String title,
        String description,
        @NotNull @DecimalMin("0.0") BigDecimal price,
        @NotBlank String platform,
        @NotBlank String genre,
        @Min(0) int stock,
        String imageUrl
) {}