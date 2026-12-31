package com.granbazar.bazar.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductCreateRequestDTO(
        @NotBlank(message = "El nombre del producto es necesario")
        String name,
         String brand,
         Double cost,
         Double availableQuantity) {
}
