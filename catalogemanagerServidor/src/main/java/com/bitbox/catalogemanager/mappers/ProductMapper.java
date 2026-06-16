package com.bitbox.catalogemanager.mappers;

import com.bitbox.catalogemanager.dtos.ProductDTO;
import com.bitbox.catalogemanager.model.Product;
import com.bitbox.catalogemanager.model.ProductPriceReduction;
import org.mapstruct.Mapper;

import java.util.Collection;

@Mapper(componentModel = "spring", uses = {SupplierMapper.class, UserMapper.class, DeactivationMapper.class})
public interface ProductMapper {

 public Product toEntity (ProductDTO dto);

 public ProductDTO toDTO (Product product);

 public Collection<Product> toEntity (Collection<ProductDTO> dto);

 public Collection<ProductDTO> toDTO (Collection<Product> entity);

}