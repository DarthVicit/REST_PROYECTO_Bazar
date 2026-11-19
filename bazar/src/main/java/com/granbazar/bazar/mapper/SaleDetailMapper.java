package com.granbazar.bazar.mapper;

import com.granbazar.bazar.dto.ProductDTO;
import com.granbazar.bazar.dto.SaleDetailDTO;
import com.granbazar.bazar.model.SaleDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SaleDetailMapper {

    @Autowired
    SaleDetailMapper(ProductMapper productMapper){
        this.productMapper=productMapper;
    }
    private final ProductMapper productMapper;

    public SaleDetailDTO toDTO (SaleDetail saleDetail){
       return new SaleDetailDTO(
               saleDetail.getIdSaleDetail(),
               saleDetail.getQuantityProducts(),
               saleDetail.getUnitPrice(),
               productMapper.toDTO(saleDetail.getProduct())
       );

    }




}
