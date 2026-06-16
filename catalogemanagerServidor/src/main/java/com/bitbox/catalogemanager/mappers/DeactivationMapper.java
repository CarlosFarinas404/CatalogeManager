package com.bitbox.catalogemanager.mappers;

import com.bitbox.catalogemanager.dtos.DeactivationDTO;
import com.bitbox.catalogemanager.model.Deactivation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface DeactivationMapper {

    @Mapping(target = "product", ignore = true)
    public DeactivationDTO toDTO (Deactivation entity);

    @Mapping(target = "product", ignore = true)
    public Deactivation toEntity(DeactivationDTO dto);

}
