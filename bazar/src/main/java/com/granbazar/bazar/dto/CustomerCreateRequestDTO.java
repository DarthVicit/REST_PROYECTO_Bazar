package com.granbazar.bazar.dto;

import com.granbazar.bazar.model.Sale;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record CustomerCreateRequestDTO(
        @NotBlank(message = "El nombre del cliente es necesario")
        String name,
         String lastName,
         String dni,
         List<Sale>sales) {
}
