package com.bitbox.catalogemanager.dtos;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
public class SupplierDTO extends BaseDTO{

    private String supplierName;
    private String country;
    private Set<ProductDTO> suppliedProducts = new HashSet<>();

}
