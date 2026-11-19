package com.granbazar.bazar.service;

import com.granbazar.bazar.dto.*;
import com.granbazar.bazar.model.Sale;

import java.time.LocalDate;
import java.util.List;

public interface ISaleService {
    SaleDTO getSale (Long id);
    List<SaleDTO> getAllSales();
    SaleDTO newSale(NewSaleRequestDTO newSaleRequestDTO);
    SaleDTO editSale (Sale sale);
    String deleteSale (Long id);
    List<ProductDTO> saleProducts(Long id);
    SalesOfDayDTO salesOfTheDay(String dateConvertion);
    MaxSaleDTO getMaxSale();


}
