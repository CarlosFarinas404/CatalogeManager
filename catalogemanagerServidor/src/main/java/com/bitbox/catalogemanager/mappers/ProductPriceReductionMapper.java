package com.bitbox.catalogemanager.mappers;

import com.bitbox.catalogemanager.dtos.ProductPriceReductionDTO;
import com.bitbox.catalogemanager.model.ProductPriceReduction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collection;

@Mapper(componentModel = "spring", uses = {PriceReductionMapper.class})
public interface ProductPriceReductionMapper {

    @Mapping(target = "product", ignore = true)
    public ProductPriceReductionDTO toDTO(ProductPriceReduction productPriceReduction);
    public ProductPriceReduction toEntity(ProductPriceReductionDTO productPriceReductiondto);
    public Collection<ProductPriceReductionDTO> toDTO(Collection<ProductPriceReduction> productPriceReduction);
    public Collection<ProductPriceReduction> toEntity(Collection<ProductPriceReductionDTO> productPriceReductiondto);

}
