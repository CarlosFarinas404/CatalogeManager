package com.bitbox.catalogemanager.mappers;

import com.bitbox.catalogemanager.dtos.SupplierDTO;
import com.bitbox.catalogemanager.model.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collection;

@Mapper(componentModel = "spring", uses = ProductMapper.class)
public interface SupplierMapper {

    @Mapping(target = "suppliedProducts", ignore = true)
    SupplierDTO toDTO(Supplier entity);

    @Mapping(target = "suppliedProducts", ignore = true)
    Supplier toEntity(SupplierDTO dto);

    Collection<SupplierDTO> toDTO (Collection<Supplier> entities);

    Collection<Supplier> toEntity (Collection<SupplierDTO> entities);

}
