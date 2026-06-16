package com.bitbox.catalogemanager.mappers;

import com.bitbox.catalogemanager.dtos.UserDTO;
import com.bitbox.catalogemanager.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Collection;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "createdProducts", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "deactivations", ignore = true)
    UserDTO toDTO(User entity);

    @Mapping(target = "createdProducts", ignore = true)
    @Mapping(target = "deactivations", ignore = true)
    User toEntity(UserDTO dto);

    Collection<User> toEntity (Collection<UserDTO> collection);

    Collection<UserDTO> toDTO(Collection<User> collection);

}