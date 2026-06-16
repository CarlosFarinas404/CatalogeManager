package com.bitbox.catalogemanager.repository;

import com.bitbox.catalogemanager.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    public Collection<Supplier> findAllBySuppliedProductsId(Long suppliedProductId);

}
