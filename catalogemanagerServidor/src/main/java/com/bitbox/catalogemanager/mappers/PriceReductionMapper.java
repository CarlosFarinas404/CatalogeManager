package com.bitbox.catalogemanager.mappers;

import com.bitbox.catalogemanager.dtos.PriceReductionDTO;
import com.bitbox.catalogemanager.model.PriceReduction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import javax.swing.text.html.parser.Entity;

@Mapper(componentModel = "spring")
public interface PriceReductionMapper {

    @Mapping(target = "products", ignore = true)
    PriceReduction toEntity (PriceReductionDTO priceReductionDTO);

    @Mapping(target = "products", ignore = true)
    PriceReductionDTO toDTO (PriceReduction priceReduction);

}
