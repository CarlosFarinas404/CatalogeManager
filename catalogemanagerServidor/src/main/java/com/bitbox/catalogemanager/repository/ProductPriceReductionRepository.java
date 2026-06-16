package com.bitbox.catalogemanager.repository;

import com.bitbox.catalogemanager.model.PriceReduction;
import com.bitbox.catalogemanager.model.ProductPriceReduction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProductPriceReductionRepository extends JpaRepository<ProductPriceReduction, Long> {

    public List<ProductPriceReduction> findReferenceByProductId(Long productId);

}
