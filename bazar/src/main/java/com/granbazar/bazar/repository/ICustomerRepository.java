package com.granbazar.bazar.repository;

import com.granbazar.bazar.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ICustomerRepository extends JpaRepository <Customer,Long> {

    Optional<Customer> findByName(String name);
    List<Customer> findAllByActiveTrue();
}
