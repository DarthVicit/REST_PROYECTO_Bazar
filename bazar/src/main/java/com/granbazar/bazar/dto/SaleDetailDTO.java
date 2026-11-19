package com.granbazar.bazar.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class SaleDetailDTO {
    private Long idSaleDetail;
    private Double quantityProducts;
    private Double unitPrice;
    private ProductDTO product;

}
