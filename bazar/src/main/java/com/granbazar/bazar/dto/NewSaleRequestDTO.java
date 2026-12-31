package com.granbazar.bazar.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class NewSaleRequestDTO {
    @NotNull(message = "El id del cliente es necesario")
    private Long customerId;
    @NotNull(message = "Los detalles de la venta son necesarios")
    private List<NewSaleDetailDTO> saleDetail;

}
