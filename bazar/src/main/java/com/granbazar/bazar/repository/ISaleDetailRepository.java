package com.granbazar.bazar.repository;

import com.granbazar.bazar.model.SaleDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ISaleDetailRepository extends JpaRepository <SaleDetail,Long> {


    List<SaleDetail> findBySale_SaleCode(Long saleCode);
}
