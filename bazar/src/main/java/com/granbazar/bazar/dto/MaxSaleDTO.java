package com.granbazar.bazar.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaxSaleDTO {
    private Long saleCode;
    private Double total;
    private Double quantityProducts;
    private String customerName;
    private String customerLastName;


}
