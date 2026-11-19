package com.granbazar.bazar.service;

import com.granbazar.bazar.dto.*;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService implements ISaleService{

    @Autowired
    ISaleRepository saleRepository;

    @Autowired
    IProductRepository productRepository;

    @Autowired
    ICustomerRepository customerRepository;

    @Autowired
    ISaleDetailRepository saleDetailRepository;

    private final SaleMapper saleMapper;
    private final ProductMapper productMapper;
            SaleService(SaleMapper saleMapper, ProductMapper productMapper){
                this.saleMapper=saleMapper;
                this.productMapper = productMapper;
            }




    @Override
    public SaleDTO getSale(Long id) {
        return saleMapper.toDTO(saleRepository.findById(id).orElseThrow(()->new RuntimeException("Introduce un id correcto")));
    }

    @Override
    public List<SaleDTO> getAllSales() {
        return saleRepository.findAllByActiveTrue()
                .stream()
                .map(sale -> saleMapper.toDTO(sale))
                .toList()
                ;
    }

    @Override
    public SaleDTO newSale(NewSaleRequestDTO newSaleRequestDTO) {
             Customer customer = customerRepository.findById(newSaleRequestDTO.getCustomerId())
                     .orElseThrow(()-> new RuntimeException("No se encuentra el cliente para la venta"));
        Sale sale= new Sale();
        sale.setACustomer(customer);

            List<NewSaleDetailDTO> newSaleDetailDTOList=newSaleRequestDTO.getSaleDetail();
            List<SaleDetail> saleDetails=new ArrayList<>();
            Double total= (double) 0;
            for (NewSaleDetailDTO saleDetailDTO:newSaleDetailDTOList){
                Product validateProduct= productRepository.findById(saleDetailDTO.getProductId()).orElseThrow(()->new RuntimeException("El id del producto "+ saleDetailDTO.getProductId() +" no existe, por favor agregar un valor válido"));
                Double quantity=validateProduct.getAvailableQuantity();
                if (saleDetailDTO.getQuantityProducts()<=0){
                    throw new RuntimeException("La cantidad de productos de "+validateProduct.getName()  +" a solicitar debe ser mayor a cero");
                } else if (saleDetailDTO.getQuantityProducts()>quantity) {
                    throw new RuntimeException("No hay inventario suficiente para la cantidad requerida de este producto: "+validateProduct.getName());
                }

                validateProduct.setAvailableQuantity(validateProduct.getAvailableQuantity()-saleDetailDTO.getQuantityProducts());
                productRepository.save(validateProduct);

                SaleDetail saleDetail=new SaleDetail();
                saleDetail.setProduct(validateProduct);
                saleDetail.setQuantityProducts(saleDetailDTO.getQuantityProducts());
                saleDetail.setUnitPrice(validateProduct.getCost());
                saleDetail.setSale(sale);

                saleDetails.add(saleDetail);

                total=(validateProduct.getCost()*saleDetail.getQuantityProducts())+total;

            }
            sale.setSaleDate(LocalDate.now());
            sale.setSaleDetails(saleDetails);
            sale.setTotal(total);

        return saleMapper.toDTO(saleRepository.save(sale));
    }

    @Override
    public SaleDTO editSale(Sale sale) {
                Sale saleEdit=saleRepository.findById(sale.getSaleCode()).orElseThrow(()-> new RuntimeException("Introduce una venta con un id válido"));
                saleEdit.setSaleDate(sale.getSaleDate());
                saleEdit.setTotal(sale.getTotal());
                saleEdit.setSaleDetails(sale.getSaleDetails());

                return saleMapper.toDTO(saleRepository.save(saleEdit));
    }

    @Override
    public String deleteSale(Long id) {
                Sale sale= saleRepository.findById(id).orElseThrow(()->new RuntimeException("La venta con el código de venta "+id +" no existe, por favor intentar con un id existente"));
                sale.setActive(false);
                saleRepository.save(sale);
        return "La venta con el sale code "+sale.getSaleCode()+" ha sido eliminada";
    }

    @Override
    public List<ProductDTO> saleProducts(Long id) {
        return saleDetailRepository.findBySale_SaleCode(id)
                .stream()
                .map(saleDetail -> productMapper.toDTO(saleDetail.getProduct()))
                .toList()
                ;
    }

    @Override
    public SalesOfDayDTO salesOfTheDay(String dateConvertion) {
                LocalDate date=LocalDate.parse(dateConvertion);
        List<Sale> saleList=saleRepository.findAllBySaleDate(date);
        Integer quantityOfSales=saleList.size();
        Double total=0.0;
        for(Sale sale:saleList){
            total=sale.getTotal()+total;
        }
        return new SalesOfDayDTO(total,quantityOfSales);

    }

    @Override
    public MaxSaleDTO getMaxSale() {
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
        return maxSaleDTO;
    }
}
