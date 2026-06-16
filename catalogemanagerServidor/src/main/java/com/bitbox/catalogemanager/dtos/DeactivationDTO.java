package com.bitbox.catalogemanager.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeactivationDTO extends BaseDTO{

    private UserDTO deactivatedBy;
    private ProductDTO product;
    private String reason;

}
