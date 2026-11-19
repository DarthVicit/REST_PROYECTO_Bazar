package com.granbazar.bazar.service;

import com.granbazar.bazar.dto.CustomerDTO;
import com.granbazar.bazar.dto.ProductDTO;
import com.granbazar.bazar.dto.SaleDetailDTO;
import com.granbazar.bazar.dto.SaleDTO;
import com.granbazar.bazar.mapper.CustomerMapper;
import com.granbazar.bazar.model.Customer;
import com.granbazar.bazar.repository.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService implements ICustomerService{
    @Autowired
    ICustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    @Autowired
    public CustomerService(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }

    @Override
    public CustomerDTO getCustomer(Long id) {
        return customerMapper.toDTO(customerRepository.findById(id).orElseThrow(()-> new RuntimeException("No se puede encontrar el cliente con el ID: "+id)));
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAllByActiveTrue()
                .stream()
                .map(customerMapper::toDTO/*customer -> new CustomerDTO(
                        customer.getIdClient(),
                        customer.getName(),
                        customer.getLastName(),
                        customer.getDni(),

                        customer.getSales()
                                .stream()
                                .map(new SaleDTO(sale.getSaleCode(),
                                        sale.getSaleDate(),
                                        sale.getTotal(),
                                        sale.getSaleDetails()
                                                .stream()
                                                .map(saleDetail -> new SaleDetailDTO(saleDetail.getIdSaleDetail(),
                                                        saleDetail.getQuantityProducts(),
                                                        saleDetail.getUnitPrice(),
                                                        new ProductDTO(saleDetail.getProduct().getProductId(),
                                                                saleDetail.getProduct().getName(),
                                                                saleDetail.getProduct().getBrand(),
                                                        saleDetail.getProduct().getCost(),
                                                        saleDetail.getProduct().getAvailableQuantity()
                                                        )

                                                        )
                                                ).collect(Collectors.toList())



                                ).collect(Collectors.toList())

                        )*/




                ).collect(Collectors.toList());

    }

    @Override
    public CustomerDTO newCustomer(Customer customer) {
        return customerMapper.toDTO(customerRepository.save(customer));

    }

    @Override
    public String deleteCustomer(Long id) {
        Customer custo=customerRepository.findById(id).orElseThrow(()->new RuntimeException("El cliente con el id "+id +" no esxiste"));
        custo.setActive(false);
        customerRepository.save(custo);
        return "El cliente con el ID "+custo.getIdClient()+" ha sido deshabilitado";
    }

    @Override
    public CustomerDTO editCustomer(Customer customer) {
        Customer custo=new Customer();

        if(customer.getIdClient()!= null){
            custo=customerRepository.findById(customer.getIdClient()).orElseThrow(()-> new RuntimeException("Error"));
            custo.setName(customer.getName());
            custo.setLastName(customer.getLastName());
            custo.setDni(customer.getDni());
            custo.setSales(customer.getSales());

        } else {
            throw new RuntimeException("Introduce un valor con un id válido");
        }


        return customerMapper.toDTO(customerRepository.save(custo));
    }
}
