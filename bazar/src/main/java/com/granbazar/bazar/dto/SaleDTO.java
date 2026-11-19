package com.granbazar.bazar.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SaleDTO {
   /* public SalesDTO(Long saleCode){
        this.saleCode=saleCode;
    }*/

    private Long saleCode;

    private LocalDate saleDate;

    private Double total;

    private List<SaleDetailDTO> saleDetails;



}
