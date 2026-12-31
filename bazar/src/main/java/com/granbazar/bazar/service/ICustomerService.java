package com.granbazar.bazar.service;

import com.granbazar.bazar.dto.CustomerCreateRequestDTO;
import com.granbazar.bazar.dto.CustomerDTO;
import com.granbazar.bazar.model.Customer;

import java.util.List;

public interface ICustomerService {
     CustomerDTO getCustomer(Long id);
   List<CustomerDTO> getAllCustomers();
     CustomerDTO newCustomer(CustomerCreateRequestDTO customerCreateRequestDTO);
     String deleteCustomer (Long id);
     CustomerDTO editCustomer (Customer customer);
}
