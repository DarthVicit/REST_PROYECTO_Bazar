package com.granbazar.bazar.controller;

import com.granbazar.bazar.dto.*;
import com.granbazar.bazar.model.Sale;
import com.granbazar.bazar.service.ISaleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/")
public class SaleController {

  private final ISaleService saleService;

    public SaleController(ISaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping ("ventas/crear")
    public ResponseEntity<SaleDTO> newSale(@Valid @RequestBody NewSaleRequestDTO newSaleRequestDTO){
                    SaleDTO saleDTO=saleService.newSale(newSaleRequestDTO);
                    return ResponseEntity.ok(saleDTO);
    }

    @GetMapping("ventas")
    public ResponseEntity<List<SaleDTO>> getAllSales(){
        return ResponseEntity.ok(saleService.getAllSales());
    }

    @GetMapping("ventas/{id}")
    public ResponseEntity<SaleDTO> getSale (@PathVariable Long id){

        return ResponseEntity.ok(saleService.getSale(id));

    }
    @DeleteMapping("ventas/eliminar/{id}")
    public ResponseEntity<String> deleteSale(Long id){
        return ResponseEntity.ok(saleService.deleteSale(id));
    }

    @PutMapping("ventas/edita'r/{id}")
    public ResponseEntity<SaleDTO> editSale(@RequestBody Sale sale, @PathVariable Long id){
        sale.setSaleCode(id);
        return ResponseEntity.ok(saleService.editSale(sale));
    }


    @GetMapping("ventas/productos/{id}")
    public ResponseEntity<List<ProductDTO>> getProductsSale(@PathVariable Long id){

     return ResponseEntity.ok(saleService.saleProducts(id));
    }

    @GetMapping("ventas/fecha/{date}")
    public ResponseEntity<SalesOfDayDTO> salesOfDay(@PathVariable String date){

        return  ResponseEntity.ok(saleService.salesOfTheDay(date));
    }
    @GetMapping("ventas/mayor_venta")
   public  ResponseEntity<MaxSaleDTO> getMaxSale(){

     return ResponseEntity.ok(saleService.getMaxSale());
    }

}
