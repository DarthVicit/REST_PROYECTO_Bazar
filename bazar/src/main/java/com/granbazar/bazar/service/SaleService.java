package com.granbazar.bazar.service;

import com.granbazar.bazar.dto.*;
import com.granbazar.bazar.mapper.CustomerMapper;
import com.granbazar.bazar.mapper.ProductMapper;
import com.granbazar.bazar.mapper.SaleMapper;
import com.granbazar.bazar.model.Customer;
import com.granbazar.bazar.model.Product;
import com.granbazar.bazar.model.Sale;
import com.granbazar.bazar.model.SaleDetail;
import com.granbazar.bazar.repository.ICustomerRepository;
import com.granbazar.bazar.repository.IProductRepository;
import com.granbazar.bazar.repository.ISaleDetailRepository;
import com.granbazar.bazar.repository.ISaleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SaleService implements ISaleService{


    private final ISaleRepository saleRepository;
    private final IProductRepository productRepository;
    private final ICustomerRepository customerRepository;
    private final ISaleDetailRepository saleDetailRepository;
    private final SaleMapper saleMapper;
    private final ProductMapper productMapper;
    private final ObjectMapper objectMapper;
    private final CustomerMapper customerMapper;




    @Override
    public SaleDTO getSale(Long id) {
        log.info("Obteniendo venta con el ID:{}",id.toString());
        SaleDTO saleDTO =saleMapper.toDTO(saleRepository.findById(id).orElseThrow(()->new RuntimeException("Introduce un id correcto")));
        log.info("Venta con el ID {} es :{}",id.toString(),objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(saleDTO));
        return saleDTO;
    }

    @Override
    public List<SaleDTO> getAllSales() {
        log.info("Obteniendo todas las ventas");
        List<SaleDTO>sales= saleRepository.findAllByActiveTrue()
                .stream()
                .map(sale -> saleMapper.toDTO(sale))
                .toList();
        log.info("Las ventas son: {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(sales));
        return sales;
    }

    @Override
    public SaleDTO newSale(NewSaleRequestDTO newSaleRequestDTO) {
        log.info("Iniciando proceso de creación de venta para cliente ID: {}",
                newSaleRequestDTO.getCustomerId());
        //bucar cliente y si no lo encuentra lanzar excepcion
             Customer customer = customerRepository.findById(newSaleRequestDTO.getCustomerId())
                     .orElseThrow(()-> {
                         log.warn("Cliente no encontrado{}",newSaleRequestDTO.getCustomerId());
                         return new RuntimeException("No se encuentra el cliente para la venta");});
             CustomerDTO customerDTO=customerMapper.toDTO(customer);
             log.debug("Cliente encontrado",objectMapper.writerWithDefaultPrettyPrinter()
                     .writeValueAsString(customerDTO));
        Sale sale= new Sale();
        //se agrega el cliente al objeto venta a guardar
        sale.setACustomer(customer);
            //lee el saledetail de la request
            List<NewSaleDetailDTO> newSaleDetailDTOList=newSaleRequestDTO.getSaleDetail();
            //crea la sale details que será guardada con la venta al final
            List<SaleDetail> saleDetails=new ArrayList<>();
            //se inicializa la variable del total de la venta
            Double total= (double) 0;
            for (NewSaleDetailDTO saleDetailDTO:newSaleDetailDTOList){
                log.debug("Procesando producto ID: {}, cantidad solicitada: {}",
                        saleDetailDTO.getProductId(), saleDetailDTO.getQuantityProducts());
                //se valida si el producto existe
                Product validateProduct= productRepository.findById(saleDetailDTO.getProductId()).orElseThrow
                        (()->{
                         log.warn("Producto no encontrado  con ID: {}",saleDetailDTO.getProductId());
                         return new RuntimeException("El id del producto "+ saleDetailDTO.getProductId() +" no existe, por favor agregar un valor válido");
                        });
                //se obtiene la cantidad total de productos
                Double quantity=validateProduct.getAvailableQuantity();
                //si se introduce un valor inválido o si se introduce inventario insuficiente manda una excepción
                if (saleDetailDTO.getQuantityProducts()<=0){
                    log.warn("La cantidad {} es inválida para esta operación",quantity.toString());
                    throw new RuntimeException("La cantidad de productos de "+validateProduct.getName()  +" a solicitar debe ser mayor a cero");
                }
                if (saleDetailDTO.getQuantityProducts()>quantity) {
                    log.warn("Inventario insuficiente para producto: {}. Disponible: {}, solicitado: {}",
                            validateProduct.getName(), quantity, saleDetailDTO.getQuantityProducts());
                    throw new RuntimeException("No hay inventario suficiente para la cantidad requerida de este producto: "+validateProduct.getName());
                }


                //se actualiza la cantidad de productos disponibles en inventario
                validateProduct.setAvailableQuantity(validateProduct.getAvailableQuantity()-saleDetailDTO.getQuantityProducts());
                //se guarda el producto con la información actualizada
                productRepository.save(validateProduct);

                log.debug("Inventario actualizado. Producto: {}, cantidad solicitada: {} ,inventario restante: {}",
                        validateProduct.getName(), saleDetailDTO.getQuantityProducts(),validateProduct.getAvailableQuantity());

                //se crea  el objeto sale detail y se agrega sus valores
                SaleDetail saleDetail=new SaleDetail();
                saleDetail.setProduct(validateProduct);
                saleDetail.setQuantityProducts(saleDetailDTO.getQuantityProducts());
                saleDetail.setUnitPrice(validateProduct.getCost());
                saleDetail.setSale(sale);

                //se guarda sale details en una lista que se guardara al final en conjunto con el objeto de ventas
                saleDetails.add(saleDetail);
                //se suma el total de cada producto
                total=(validateProduct.getCost()*saleDetail.getQuantityProducts())+total;

            }
            //se agregan los valores restantes al objeto venta
            sale.setSaleDate(LocalDate.now());
            sale.setSaleDetails(saleDetails);
            sale.setTotal(total);

            //guarda la venta y la transforma en un dto de venta
            SaleDTO saleSaved=saleMapper.toDTO(saleRepository.save(sale));
            log.info("Venta guardada {}",objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(saleSaved));
            return saleSaved;
    }

    @Override
    public SaleDTO editSale(Sale sale) {
                //se valida si el objeto venta a modificar existe y si existe se guardan sus valores
                Sale saleEdit=saleRepository.findById(sale.getSaleCode()).orElseThrow(()-> new RuntimeException("Introduce una venta con un id válido"));
                saleEdit.setSaleDate(sale.getSaleDate());
                saleEdit.setTotal(sale.getTotal());
                saleEdit.setSaleDetails(sale.getSaleDetails());
                SaleDTO saleDTO=saleMapper.toDTO(saleRepository.save(saleEdit));
                log.info("Venta editada {}", objectMapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(saleDTO));
                return saleDTO;
    }

    @Override
    public String deleteSale(Long id) {
                Sale sale= saleRepository.findById(id).orElseThrow(()->new RuntimeException("La venta con el código de venta "+id +" no existe, por favor intentar con un id existente"));
                sale.setActive(false);
                saleRepository.save(sale);
                log.info("Venta deshabilitada Active:{}",sale.getActive());
        return "La venta con el sale code "+sale.getSaleCode()+" ha sido eliminada";
    }

    @Override
    public List<ProductDTO> saleProducts(Long id) {
        log.info("Procesando lista de produtos por venta");
         List<ProductDTO> productList= saleDetailRepository.findBySale_SaleCode(id)
                .stream()
                .map(saleDetail -> productMapper.toDTO(saleDetail.getProduct()))
                .toList()
                ;
         log.info("Lista de productos por venta: {}",objectMapper.writerWithDefaultPrettyPrinter()
                 .writeValueAsString(productList));
         return productList;
    }

    @Override
    public SalesOfDayDTO salesOfTheDay(String dateConvertion) {
        log.info("Procesando total de las ventas del día y cantidad de ventas totales: {}",dateConvertion);
                LocalDate date=LocalDate.parse(dateConvertion);
        List<Sale> saleList=saleRepository.findAllBySaleDate(date);
        Integer quantityOfSales=saleList.size();
        Double total=0.0;
        for(Sale sale:saleList){
            total=sale.getTotal()+total;
        }
        SalesOfDayDTO salesOfDayDTO=new SalesOfDayDTO(total,quantityOfSales);
        log.info("Las ventas del día son {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(salesOfDayDTO));
        return salesOfDayDTO;

    }

    @Override
    public MaxSaleDTO getMaxSale() {
                //se obtiene la venta máxima y se guarda en un dto para regresarlo al usuario
        log.info("Obteniendo la venta máxima");
        Sale maxSale=saleRepository.findTopByOrderByTotalDesc().orElseThrow(()->new RuntimeException("No hay ventas aun"));
        MaxSaleDTO maxSaleDTO=new MaxSaleDTO();

        maxSaleDTO.setSaleCode(maxSale.getSaleCode());
        maxSaleDTO.setCustomerName(maxSale.getACustomer().getName());
        maxSaleDTO.setCustomerLastName(maxSale.getACustomer().getLastName());
        maxSaleDTO.setTotal(maxSale.getTotal());
        Double totalQuantityProducts=maxSale.getSaleDetails()
                .stream()
                .mapToDouble(SaleDetail::getQuantityProducts)
                .sum();
        maxSaleDTO.setQuantityProducts(totalQuantityProducts);
        log.info("La venta máxima del día es: {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(maxSaleDTO));
        return maxSaleDTO;
    }
}
