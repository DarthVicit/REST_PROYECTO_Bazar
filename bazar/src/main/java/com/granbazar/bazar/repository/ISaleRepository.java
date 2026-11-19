package com.granbazar.bazar.repository;

import com.granbazar.bazar.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ISaleRepository extends JpaRepository <Sale,Long> {
    List<Sale> findAllByActiveTrue();
    List<Sale> findAllBySaleDate(LocalDate date);
    Optional<Sale> findTopByOrderByTotalDesc();

}
