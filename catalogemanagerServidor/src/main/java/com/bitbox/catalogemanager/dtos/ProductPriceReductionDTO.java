package com.bitbox.catalogemanager.dtos;

import com.bitbox.catalogemanager.model.PriceReduction;
import com.bitbox.catalogemanager.model.Product;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class ProductPriceReductionDTO extends BaseDTO{

    private ProductDTO product;
    private PriceReductionDTO priceReduction;
    private LocalDate startDate;
    private LocalDate endDate;

}
