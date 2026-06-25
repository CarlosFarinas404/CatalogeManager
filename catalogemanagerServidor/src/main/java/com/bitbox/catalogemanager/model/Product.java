package com.bitbox.catalogemanager.model;

import com.bitbox.catalogemanager.enums.StateEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Product extends BaseModel{

    @Column(name = "productName", nullable = false)
    private String productName;
    @Column(name = "description")
    private String description;
    @Column(name = "unitPrice", nullable = false)
    private Double unitPrice;
    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false, length = 20)
    private StateEnum state;
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "product_supplier",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "supplier_id")
    )
    private Set<Supplier> suppliers = new HashSet<>();
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private Set<ProductPriceReduction> productPricesReduction;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id", nullable = false)
    private User creator;
    @OneToOne(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private Deactivation deactivation;

}
