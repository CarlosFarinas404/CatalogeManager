package com.bitbox.catalogemanager.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Getter
@Setter
public class PriceReduction extends BaseModel{

    @Column(name = "reductionName", nullable = false)
    private String reductionName;
    @Column(name = "reductionDescription")
    private String reductionDescription;
    @Column(name = "reductionAmount", nullable = false)
    private Double reductionPercent;
    @OneToMany(mappedBy = "priceReduction")
    private Set<ProductPriceReduction> products;

}
