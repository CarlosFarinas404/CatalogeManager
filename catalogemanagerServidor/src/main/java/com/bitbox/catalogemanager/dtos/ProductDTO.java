package com.bitbox.catalogemanager.dtos;

import com.bitbox.catalogemanager.enums.StateEnum;
import com.bitbox.catalogemanager.model.Deactivation;
import com.bitbox.catalogemanager.model.ProductPriceReduction;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
public class ProductDTO extends BaseDTO{

    private String productName;
    private String description;
    private Double unitPrice;
    private StateEnum state;
    private Set<SupplierDTO> suppliers = new HashSet<>();
    private Set<ProductPriceReductionDTO>pricesReduction;
    private UserDTO creator;
    private DeactivationDTO deactivation;

}
