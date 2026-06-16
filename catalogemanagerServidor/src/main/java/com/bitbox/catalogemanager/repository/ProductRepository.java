package com.bitbox.catalogemanager.repository;

import com.bitbox.catalogemanager.enums.StateEnum;
import com.bitbox.catalogemanager.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    public Collection<Product> findAllByCreatorId(Long creator);

    public Collection<Product> findAllBySuppliersId(Long supplierId);

    public Collection<Product> findAllByState(StateEnum stateEnum);
}
