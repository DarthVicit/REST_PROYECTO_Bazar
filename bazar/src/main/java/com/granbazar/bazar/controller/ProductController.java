package com.granbazar.bazar.controller;

import com.granbazar.bazar.dto.ProductCreateRequestDTO;
import com.granbazar.bazar.dto.ProductDTO;
import com.granbazar.bazar.model.Product;
import com.granbazar.bazar.service.IProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class ProductController {

    private final IProductService productService;

    public ProductController(IProductService productService){
        this.productService=productService;
    }

    @GetMapping("productos/{idProduct}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable Long idProduct){
        return ResponseEntity.ok(productService.getProduct(idProduct));
    }

    @GetMapping("productos")
    public ResponseEntity<List<ProductDTO>> getAllProducts(){

        return ResponseEntity.ok(productService.allProducts());
    }

    @PostMapping("productos/crear")
    public ResponseEntity<ProductDTO> newProduct(@Valid @RequestBody ProductCreateRequestDTO productCreateRequestDTO){
        return ResponseEntity.ok(productService.newProduct(productCreateRequestDTO));
    }

    @DeleteMapping("productos/eliminar/{id}")
    public ResponseEntity<String> deleteProduct (@PathVariable Long id){
        return ResponseEntity.ok(productService.deleteProduct(id));
    }

    @PutMapping ("productos/editar/{id}")
    public ResponseEntity<ProductDTO> editProduct (@RequestBody Product product,@PathVariable Long id){
        product.setProductId(id);
        return ResponseEntity.ok(productService.editProduct(product));
    }

    @GetMapping("productos/falta_stock")
    ResponseEntity<List<ProductDTO>> lowStock(){
        return ResponseEntity.ok(productService.lowStock());
    }
}
