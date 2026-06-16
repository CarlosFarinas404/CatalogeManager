package com.bitbox.catalogemanager.mappers;

import com.bitbox.catalogemanager.dtos.PriceReductionDTO;
import com.bitbox.catalogemanager.model.PriceReduction;
import org.mapstruct.Mapper;

import javax.swing.text.html.parser.Entity;

@Mapper(componentModel = "spring")
public interface PriceReductionMapper {

    PriceReduction toEntity (PriceReductionDTO priceReductionDTO);

    PriceReductionDTO toDTO (PriceReduction priceReduction);

}
