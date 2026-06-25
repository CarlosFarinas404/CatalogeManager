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

import java.util.*;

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
        SupplierDTO result = supplierMapper.toDTO(supplier);
        Set<ProductDTO> suppliedProducts = new HashSet<>(productMapper.toDTO(
                productRepository.findAllBySuppliersId(result.getId())));
        suppliedProducts.forEach(prodto -> prodto.setSuppliers(null));
        result.setSuppliedProducts(suppliedProducts);
        return result;
    }

    @Transactional
    public List<SupplierDTO> getSuppliers(){
        return new ArrayList<>(supplierMapper.toDTO(supplierRepository.findAll()));
    }

    @Transactional
    public void addSupplier(@Nonnull SupplierDTO newSupplier) throws RuntimeException{
        if (newSupplier.getId()!=null){
            if (supplierRepository.existsById(newSupplier.getId())){
                throw new RuntimeException("That Supplier already Exist");
            }
        }
        newSupplier.setId(null);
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
        if (supplier.getId() != null && supplierRepository.existsById(supplier.getId())){
            Supplier newSupplier = supplierMapper.toEntity((supplier));
            supplierRepository.saveAndFlush(newSupplier);
            return supplierMapper.toDTO(supplierRepository.findById(supplier.getId()).get());
        }
        throw new RuntimeException("That Supplier doesn't exist");
    }

    @Transactional
    public void deleteSupplier(@Nonnull Long id) throws RuntimeException{
        if(supplierRepository.existsById(id)){
            supplierRepository.deleteById(id);
        }else{
            throw new RuntimeException("That Supplier doesn't exist");
        }

    }

}
