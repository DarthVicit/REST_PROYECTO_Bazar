package com.granbazar.bazar.service;

import com.granbazar.bazar.dto.ProductDTO;
import com.granbazar.bazar.mapper.ProductMapper;
import com.granbazar.bazar.model.Product;
import com.granbazar.bazar.repository.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService{
@Autowired
    IProductRepository productRepository;

private final ProductMapper productMapper;

@Autowired
ProductService(ProductMapper productMapper){
    this.productMapper=productMapper;
}

    @Override
    public ProductDTO getProduct(Long id) {
        return productMapper.toDTO(productRepository.findById(id).orElse(null));
    }

    @Override
    public List<ProductDTO> allProducts() {
        return productRepository.findAllByActiveTrue()
                .stream()
                .map(product-> productMapper.toDTO(product))
                .toList()
                ;
    }

    @Override
    public ProductDTO newProduct(Product product) {
        return productMapper.toDTO(productRepository.save(product));
    }

    @Override
    public String deleteProduct(Long id) {
        Product product = productRepository.findById(id).orElseThrow(()-> new RuntimeException("No se puede eliminar el producto con el id: "+id+" porque no existe"));
        product.setActive(false);
        productRepository.save(product);
        return "Se elimino el producto "+"con el id:"+id;
    }

    @Override
    public ProductDTO editProduct(Product product) {
        Product pro= new Product();
        if (product.getProductId()!= null) {
             pro = productRepository.findById(product.getProductId()).orElseThrow(() -> new RuntimeException("No se encuentra el producto con el id " + product.getProductId().toString()));
            pro.setName(product.getName());
            pro.setBrand(product.getBrand());
            pro.setCost(product.getCost());
            pro.setAvailableQuantity(product.getAvailableQuantity());
        }
        else if (product.getName()!= null && !product.getName().isBlank()){
             pro =productRepository.findByName(product.getName()).orElseThrow(()-> new RuntimeException("No se encuentra un producto con el nombre"+product.getName()));
            pro.setBrand(product.getBrand());
            pro.setCost(product.getCost());
            pro.setAvailableQuantity(product.getAvailableQuantity());
        }
        else {
            throw new RuntimeException("Introduce un valor con un id o un nombre válido");
        }





        return productMapper.toDTO(productRepository.save(pro));
    }

    @Override
    public List<ProductDTO> lowStock() {
        return productRepository.findByAvailableQuantityLessThan(5.00).
                stream()
                .map(productMapper::toDTO)
                .toList()
                ;
    }




}
