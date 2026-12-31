package com.granbazar.bazar.service;

import com.granbazar.bazar.dto.ProductCreateRequestDTO;
import com.granbazar.bazar.dto.ProductDTO;
import com.granbazar.bazar.mapper.ProductMapper;
import com.granbazar.bazar.model.Product;
import com.granbazar.bazar.repository.IProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService implements IProductService{

private final IProductRepository productRepository;
private final ProductMapper productMapper;
private final ObjectMapper objectMapper;


    @Override
    public ProductDTO getProduct(Long id) {
        log.info("Obteniendo producto con el ID {}",id.toString());
        ProductDTO productDTO=productMapper.toDTO(productRepository.findById(id).orElse(null));
        log.info("El producto es {}",objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(productDTO));
        return productDTO;
    }

    @Override
    public List<ProductDTO> allProducts() {
        log.info("Obteniendo toda la lista de productos...");
        List<ProductDTO> productDTOList=productRepository.findAllByActiveTrue()
                .stream()
                .map(product-> productMapper.toDTO(product))
                .toList();
        log.info("Los productos son {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(productDTOList));
        return  productDTOList;
    }

    @Override
    public ProductDTO newProduct(ProductCreateRequestDTO productCreateRequestDTO) {
        log.info("Creando nuevo producto...");
        Product product=new Product();
        product.setName(productCreateRequestDTO.name());
        product.setBrand(productCreateRequestDTO.brand());
        product.setCost(productCreateRequestDTO.cost());
        product.setAvailableQuantity(productCreateRequestDTO.availableQuantity());
        ProductDTO productDTO=productMapper.toDTO(productRepository.save(product));
        log.info("Producto creado {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(productDTO));
        return productDTO;
    }

    @Override
    public String deleteProduct(Long id) {
        log.info("Eliminando producto con el ID {}",id.toString());
        Product product = productRepository.findById(id).orElseThrow(()-> new RuntimeException("No se puede eliminar el producto con el id: "+id+" porque no existe"));
        product.setActive(false);
        productRepository.save(product);
        log.info("El producto con el ID {} tiene estado: {}",product.getProductId().toString(),product.getActive().toString());
        return "Se elimino el producto "+"con el id:"+id;
    }

    @Override
    public ProductDTO editProduct(Product product) {
        log.info("Editando producto con el ID {}",product.getProductId());
        Product pro;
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

        ProductDTO productDTO=productMapper.toDTO(productRepository.save(pro));
        log.info("Producto editado {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(productDTO));
        return productDTO;
    }

    @Override
    public List<ProductDTO> lowStock() {
        log.info("Obteniendo productos con poco stock");
        List<ProductDTO> lowStockList=productRepository.findByAvailableQuantityLessThan(5.00).
                stream()
                .map(productMapper::toDTO)
                .toList();
        log.info("Los productos con poco stock son {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(lowStockList));
        return lowStockList;

    }




}
