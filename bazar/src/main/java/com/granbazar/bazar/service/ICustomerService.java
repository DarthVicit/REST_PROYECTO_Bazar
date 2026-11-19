package com.granbazar.bazar.service;

import com.granbazar.bazar.dto.CustomerDTO;
import com.granbazar.bazar.model.Customer;

import java.util.List;

public interface ICustomerService {
     CustomerDTO getCustomer(Long id);
   List<CustomerDTO> getAllCustomers();
     CustomerDTO newCustomer(Customer customer);
     String deleteCustomer (Long id);
     CustomerDTO editCustomer (Customer customer);
}
