package com.granbazar.bazar.mapper;

import com.granbazar.bazar.dto.CustomerDTO;
import com.granbazar.bazar.dto.ProductDTO;
import com.granbazar.bazar.dto.SaleDTO;
import com.granbazar.bazar.dto.SaleDetailDTO;
import com.granbazar.bazar.model.Customer;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Optional;

@Component
public class CustomerMapper {

    private final SaleMapper saleMapper;

    public CustomerMapper(SaleMapper saleMapper){
        this.saleMapper=saleMapper;
    }

    public CustomerDTO toDTO (Customer customer){

        return new CustomerDTO(
          customer.getIdClient(),
          customer.getName(),
          customer.getLastName(),
          customer.getDni(),
                Optional.ofNullable(customer.getSales())
                        .orElse(Collections.emptyList())
                  .stream()
                  .map(sale->saleMapper.toDTO(sale))
                  .toList()

        );


    }

}
