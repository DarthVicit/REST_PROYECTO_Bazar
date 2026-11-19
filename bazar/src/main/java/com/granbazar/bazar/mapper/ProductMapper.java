package com.granbazar.bazar.mapper;

import com.granbazar.bazar.dto.ProductDTO;
import com.granbazar.bazar.model.Product;
import org.springframework.stereotype.Component;


@Component
public class ProductMapper {
    public ProductDTO toDTO(Product product){

        return new ProductDTO(
                product.getProductId(),
                product.getName(),
                product.getBrand(),
                product.getCost(),
                product.getAvailableQuantity()
                );

    }
}
