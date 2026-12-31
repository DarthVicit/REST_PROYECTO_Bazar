package com.granbazar.bazar.service;


import com.granbazar.bazar.dto.ProductCreateRequestDTO;
import com.granbazar.bazar.dto.ProductDTO;
import com.granbazar.bazar.model.Product;

import java.util.List;

public interface IProductService {
       ProductDTO getProduct (Long id);
       List<ProductDTO> allProducts();
       ProductDTO newProduct (ProductCreateRequestDTO productCreateRequestDTO);
       String deleteProduct(Long id);
       ProductDTO editProduct(Product product);
       List<ProductDTO> lowStock();



}
