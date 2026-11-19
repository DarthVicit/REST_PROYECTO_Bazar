package com.granbazar.bazar.repository;

import com.granbazar.bazar.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IProductRepository extends JpaRepository<Product,Long> {

    Optional<Product> findByName(String name);

    List<Product> findAllByActiveTrue();

    List<Product> findByAvailableQuantityLessThan(Double quantity);
}
