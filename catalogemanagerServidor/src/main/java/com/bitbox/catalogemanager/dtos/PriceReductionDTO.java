package com.bitbox.catalogemanager.dtos;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
public class PriceReductionDTO extends BaseDTO{

    private String reductionName;
    private String reductionDescription;
    private Double reductionPercent;
    private Set<ProductPriceReductionDTO> products;

}
