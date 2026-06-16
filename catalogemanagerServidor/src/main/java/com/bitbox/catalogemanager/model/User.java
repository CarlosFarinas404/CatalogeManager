package com.bitbox.catalogemanager.model;

import com.bitbox.catalogemanager.enums.StateEnum;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.*;


@Entity
@Table(name="app_user")
@Getter
@Setter
public class User extends BaseModel implements UserDetails {

    @Column(name = "name", nullable = false, unique = true)
    private String name;
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    @Column(name = "password", nullable = false)
    private String password;
    @OneToMany(mappedBy = "creator", cascade = CascadeType.ALL)
    private Set<Product> createdProducts = new LinkedHashSet<>();
    @Column(name = "role")
    private String role;
    @Column(name = "state", nullable = false)
    private StateEnum state;
    @OneToMany(mappedBy = "deactivatedBy",cascade = CascadeType.ALL)
    Set<Deactivation> deactivations = new HashSet<>();

    public void createProduct(Product product){
        createdProducts.add(product);
        product.setCreator(this);
    }

    public void unCreateProduct(Product product){
        createdProducts.remove(product);
        product.setCreator(null);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }

    @Override
    public String getUsername() {
        return this.name;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}