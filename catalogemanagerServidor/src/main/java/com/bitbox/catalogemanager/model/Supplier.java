package com.bitbox.catalogemanager.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Supplier extends BaseModel{

    @Column(name = "supplierName", nullable = false)
    private String supplierName;
    @Column(name = "country", nullable = false)
    private String country;
    @ManyToMany(mappedBy = "suppliers")
    private Set<Product> suppliedProducts = new HashSet<>();

}
