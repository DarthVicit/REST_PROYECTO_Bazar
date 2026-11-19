package com.granbazar.bazar.mapper;

import com.granbazar.bazar.dto.SaleDTO;
import com.granbazar.bazar.model.Sale;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Optional;

@Component
public class SaleMapper {

    private final SaleDetailMapper saleDetailMapper;

    public SaleMapper(SaleDetailMapper saleDetailMapper){
        this.saleDetailMapper=saleDetailMapper;
    }

    public SaleDTO toDTO(Sale sale){
        return new SaleDTO(
                sale.getSaleCode(),
                sale.getSaleDate(),
                sale.getTotal(),

                Optional.ofNullable( sale.getSaleDetails())
                        .orElse(Collections.emptyList())
                        .stream()
                        .map(saleDetail -> saleDetailMapper.toDTO(saleDetail))
                        .toList()
        );
    }



}
