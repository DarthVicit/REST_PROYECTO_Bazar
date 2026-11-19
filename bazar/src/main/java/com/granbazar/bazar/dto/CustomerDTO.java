package com.granbazar.bazar.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class CustomerDTO {
    private Long idClient;
    private String name;
    private  String lastName;
    private  String dni;
    private List<SaleDTO> sales;

}
