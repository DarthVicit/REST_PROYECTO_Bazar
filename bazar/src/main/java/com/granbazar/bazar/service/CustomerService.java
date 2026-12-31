package com.granbazar.bazar.service;

import com.granbazar.bazar.dto.*;
import com.granbazar.bazar.mapper.CustomerMapper;
import com.granbazar.bazar.model.Customer;
import com.granbazar.bazar.repository.ICustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerService implements ICustomerService{
    private final ICustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final ObjectMapper objectMapper;



    @Override
    public CustomerDTO getCustomer(Long id) {
        log.info("Obteniendio el cliente con el ID {}",id.toString());
        CustomerDTO customerDTO=customerMapper.toDTO(customerRepository.findById(id).orElseThrow(()-> new RuntimeException("No se puede encontrar el cliente con el ID: "+id)));
        log.info("El cliente con el ID {} es: {}",customerDTO.getIdClient().toString(),objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(customerDTO));
        return  customerDTO;}

    @Override
    public List<CustomerDTO> getAllCustomers() {
        log.info("Obteniendo todos los clientes");
        List<CustomerDTO> customers=customerRepository.findAllByActiveTrue()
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
        log.info("Los clientes son: {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(customers));
        return customers;

    }

    @Override
    public CustomerDTO newCustomer(CustomerCreateRequestDTO customerCreateRequestDTO) {
        log.info("Creando nuevo cliente");
        Customer customer=new Customer();
        customer.setName(customerCreateRequestDTO.name());
        customer.setLastName(customerCreateRequestDTO.lastName());
        customer.setDni(customerCreateRequestDTO.dni());
        log.info("Cliente a guardar {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(customer));
        customer.setSales(customerCreateRequestDTO.sales());
        CustomerDTO customerSaved=customerMapper.toDTO(customerRepository.save(customer));
        log.info("Cliente guardado {}",objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(customerSaved));
        return customerSaved;

    }

    @Override
    public String deleteCustomer(Long id) {
        log.info("Eliminando cliente");
        Customer custo=customerRepository.findById(id).orElseThrow(()->new RuntimeException("El cliente con el id "+id +" no esxiste"));
        custo.setActive(false);
        customerRepository.save(custo);
        log.info("El cliente con el ID {} se ha eliminado. Su estado es: {}",custo.getIdClient().toString(),custo.getActive().toString());
        return "El cliente con el ID "+custo.getIdClient()+" ha sido deshabilitado";
    }

    @Override
    public CustomerDTO editCustomer(Customer customer) {
        Customer custo;
        log.info("Editar cliente con los siguientes parámetros {}",objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(customer));
        if(customer.getIdClient()!= null){
            custo=customerRepository.findById(customer.getIdClient()).orElseThrow(()->{
                log.warn("El Id no es válido o no se existe un cliente asociado");
                return new RuntimeException("Error, introduce un valor vàlido");});
            log.debug("Cliente a editar con el ID {}",objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(custo.getIdClient()));
            custo.setName(customer.getName());
            custo.setLastName(customer.getLastName());
            custo.setDni(customer.getDni());
            custo.setSales(customer.getSales());

        } else {
            log.debug("ID de cliente inválido");
            throw new RuntimeException("Introduce un valor con un id válido");
        }

        CustomerDTO customerDTO=customerMapper.toDTO(customerRepository.save(custo));
        log.info("El cliente editado es {}", objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(customerDTO));
        return customerDTO;
    }
}
