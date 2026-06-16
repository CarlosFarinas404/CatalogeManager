package com.bitbox.catalogemanager.dtos;

import com.bitbox.catalogemanager.enums.StateEnum;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
public class UserDTO extends BaseDTO{

    private String name;
    private String email;
    private String password;
    private Set<ProductDTO> createdProducts = new LinkedHashSet<>();
    private String role;
    private StateEnum state;
    Set<DeactivationDTO> deactivations = new HashSet<>();

    public void createProduct(ProductDTO product){
        createdProducts.add(product);
        product.setCreator(this);
    }

    public void unCreateProduct(ProductDTO product){
        createdProducts.remove(product);
        product.setCreator(null);
    }

}
