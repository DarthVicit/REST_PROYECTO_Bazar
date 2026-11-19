package com.granbazar.bazar.controller;

import com.granbazar.bazar.dto.*;
import com.granbazar.bazar.model.Customer;
import com.granbazar.bazar.model.Product;
import com.granbazar.bazar.model.Sale;
import com.granbazar.bazar.service.ICustomerService;
import com.granbazar.bazar.service.IProductService;
import com.granbazar.bazar.service.ISaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/")
public class Controller {
@Autowired  IProductService productService;
@Autowired  ICustomerService customerService;
@Autowired  ISaleService saleService;

    @GetMapping("productos/{idProduct}")
    public ProductDTO getProduct(@PathVariable Long idProduct){
        return productService.getProduct(idProduct);
    }

    @GetMapping("productos")
    public List<ProductDTO> getAllProducts(){
        return productService.allProducts();
    }

    @PostMapping ("productos/crear")
    public ProductDTO newProduct(@RequestBody Product product){
     return productService.newProduct(product);
    }

    @DeleteMapping("productos/eliminar/{id}")
    public String deleteProduct (@PathVariable Long id){
        return productService.deleteProduct(id);
    }

    @PutMapping ("productos/editar/{id}")
    public ProductDTO editProduct (@RequestBody Product product,@PathVariable Long id){
        product.setProductId(id);
        return productService.editProduct(product);
    }

    @GetMapping ("clientes")
    public List<CustomerDTO> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    @GetMapping("clientes/{id}")
    public CustomerDTO getCustomer(@PathVariable Long id){
        return customerService.getCustomer(id);
    }

    @PostMapping("clientes/crear")
    public CustomerDTO newCustomer (@RequestBody Customer customer){
        return customerService.newCustomer(customer);
    }

    @PutMapping("clientes/editar/{id}")
    public CustomerDTO editCustomer (@RequestBody Customer customer,@PathVariable Long id){
        customer.setIdClient(id);
        return customerService.editCustomer(customer);
    }

    @DeleteMapping("clientes/eliminar/{id}")
    public String deleteCustomer(@PathVariable Long id){
        return customerService.deleteCustomer(id);
    }

    @PostMapping ("ventas/crear")
    public SaleDTO newSale(@RequestBody NewSaleRequestDTO newSaleRequestDTO){
            return saleService.newSale(newSaleRequestDTO);
    }

    @GetMapping("ventas")
    public List<SaleDTO> getAllSales(){
        return saleService.getAllSales();
    }

    @GetMapping("ventas/{id}")
    SaleDTO getSale (@PathVariable Long id){
        return saleService.getSale(id);
    }
    @DeleteMapping("ventas/eliminar/{id}")
    String deleteSale(Long id){
        return saleService.deleteSale(id);
    }

    @PutMapping("ventas/edita'r/{id}")
    SaleDTO editSale(@RequestBody Sale sale, @PathVariable Long id){
        sale.setSaleCode(id);
        return saleService.editSale(sale);
    }

    @GetMapping("productos/falta_stock")
    List<ProductDTO> lowStock(){
        return productService.lowStock();
    }

    @GetMapping("ventas/productos/{id}")
    List<ProductDTO> getProductsSale(@PathVariable Long id){
        return saleService.saleProducts(id);
    }

    @GetMapping("ventas/fecha/{date}")
    SalesOfDayDTO salesOfDay(@PathVariable String date){

        return  saleService.salesOfTheDay(date);
    }
    @GetMapping("ventas/mayor_venta")
    MaxSaleDTO getMaxSale(){
        return saleService.getMaxSale();
    }

}
