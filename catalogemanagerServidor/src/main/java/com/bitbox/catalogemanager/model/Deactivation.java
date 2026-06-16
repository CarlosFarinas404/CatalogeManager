package com.bitbox.catalogemanager.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity()
@Getter
@Setter
public class Deactivation extends BaseModel{

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "deactivated_by_id", nullable = false)
    private User deactivatedBy;
    @OneToOne
    @JoinColumn(name = "product_id",nullable = false)
    private Product product;
    @Column(name = "reason")
    private String reason;

}
