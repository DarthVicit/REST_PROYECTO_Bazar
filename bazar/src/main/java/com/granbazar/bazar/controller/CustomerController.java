package com.granbazar.bazar.controller;

import com.granbazar.bazar.dto.CustomerCreateRequestDTO;
import com.granbazar.bazar.dto.CustomerDTO;
import com.granbazar.bazar.model.Customer;
import com.granbazar.bazar.service.ICustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class CustomerController {
    private final ICustomerService customerService;

    public CustomerController(ICustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("clientes")
    public ResponseEntity<List<CustomerDTO>> getAllCustomers(){

        return ResponseEntity.ok( customerService.getAllCustomers());
    }

    @GetMapping("clientes/{id}")
    public ResponseEntity<CustomerDTO> getCustomer(@PathVariable Long id){
        return ResponseEntity.ok(customerService.getCustomer(id));
    }

    @PostMapping("clientes/crear")
    public ResponseEntity<CustomerDTO> newCustomer (@Valid @RequestBody CustomerCreateRequestDTO customerCreateRequestDTO){

        return ResponseEntity.ok(customerService.newCustomer(customerCreateRequestDTO));
    }

    @PutMapping("clientes/editar/{id}")
    public ResponseEntity<CustomerDTO> editCustomer (@RequestBody Customer customer,@PathVariable Long id){
        customer.setIdClient(id);
        return ResponseEntity.ok(customerService.editCustomer(customer));
    }

    @DeleteMapping("clientes/eliminar/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id){
        return
                ResponseEntity.ok(customerService.deleteCustomer(id));
    }
}
