package com.bitbox.catalogemanager.service;

import com.bitbox.catalogemanager.dtos.ProductDTO;
import com.bitbox.catalogemanager.dtos.SupplierDTO;
import com.bitbox.catalogemanager.mappers.ProductMapper;
import com.bitbox.catalogemanager.mappers.SupplierMapper;
import com.bitbox.catalogemanager.model.Product;
import com.bitbox.catalogemanager.model.Supplier;
import com.bitbox.catalogemanager.repository.ProductRepository;
import com.bitbox.catalogemanager.repository.SupplierRepository;
import jakarta.annotation.Nonnull;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;

    private final SupplierMapper supplierMapper;
    private final ProductMapper productMapper;

    @Transactional
    public SupplierDTO getSupplier(Long id){
        Supplier supplier = supplierRepository.getReferenceById(id);
        return supplierMapper.toDTO(supplier);
    }

    @Transactional
    public List<SupplierDTO> getSuppliers(){
        return new ArrayList<>(supplierMapper.toDTO(supplierRepository.findAll()));
    }

    @Transactional
    public List<ProductDTO> getSuppliedProducts(Long id){
        Collection<Product> productSuppliers = productRepository.findAllBySuppliersId(id);
        if (productSuppliers == null || productSuppliers.isEmpty()){
            return new ArrayList<ProductDTO>();
        }
        return new ArrayList<ProductDTO>(productMapper.toDTO(productSuppliers));
    }

    @Transactional
    public void addSupplier(@Nonnull SupplierDTO newSupplier) throws RuntimeException{
        if (supplierRepository.existsById(newSupplier.getId())){
            throw new RuntimeException("That Supplier already Exist");
        }
        supplierRepository.saveAndFlush(supplierMapper.toEntity(newSupplier));
    }

    @Transactional
    public List<SupplierDTO> getSupplierOf(Long productId)throws RuntimeException{
        Collection<Supplier> suppliers = supplierRepository.findAllBySuppliedProductsId(productId);
        if (suppliers == null){
            throw new RuntimeException("Wasn't enable to recover the Suppliers");
        }
        Collection<SupplierDTO> suppliersEntity = supplierMapper.toDTO(suppliers);
        return new ArrayList<>(suppliersEntity);
    }

    @Transactional
    public SupplierDTO editSupplier(@Nonnull SupplierDTO supplier) throws RuntimeException{
        if (supplierRepository.existsById(supplier.getId())){
            Supplier newSupplier = supplierMapper.toEntity((supplier));
            supplierRepository.saveAndFlush(newSupplier);
            return supplierMapper.toDTO(supplierRepository.findById(supplier.getId()).get());
        }
        throw new RuntimeException("That Supplier doesn't exist");
    }

    @Transactional
    public void deleteSupplier(@Nonnull SupplierDTO supplier) throws RuntimeException{
        if(supplierRepository.existsById(supplier.getId())){
            supplierRepository.deleteById(supplier.getId());
        }
        throw new RuntimeException("That Supplier doesn't exist");
    }

    @Transactional
    public void addProductToSupplier(ProductDTO product, SupplierDTO supplier){
        //TODO
    }
}
