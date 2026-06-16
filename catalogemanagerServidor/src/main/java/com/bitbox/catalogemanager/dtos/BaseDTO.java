package com.bitbox.catalogemanager.dtos;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class BaseDTO {

    private Long id;
    private LocalDate createdAt;
    private LocalDate updatedAt;

}
