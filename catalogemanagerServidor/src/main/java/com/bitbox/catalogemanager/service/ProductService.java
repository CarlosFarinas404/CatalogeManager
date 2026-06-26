package com.bitbox.catalogemanager.service;

import com.bitbox.catalogemanager.dtos.PriceReductionDTO;
import com.bitbox.catalogemanager.dtos.ProductDTO;
import com.bitbox.catalogemanager.dtos.ProductPriceReductionDTO;
import com.bitbox.catalogemanager.dtos.SupplierDTO;
import com.bitbox.catalogemanager.enums.StateEnum;
import com.bitbox.catalogemanager.mappers.DeactivationMapper;
import com.bitbox.catalogemanager.mappers.ProductMapper;
import com.bitbox.catalogemanager.mappers.ProductPriceReductionMapper;
import com.bitbox.catalogemanager.mappers.SupplierMapper;
import com.bitbox.catalogemanager.model.*;
import com.bitbox.catalogemanager.repository.DeactivationRepository;
import com.bitbox.catalogemanager.repository.ProductRepository;
import com.bitbox.catalogemanager.repository.SupplierRepository;
import com.bitbox.catalogemanager.repository.UserRepository;
import jakarta.annotation.Nonnull;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.logging.Logger;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final DeactivationRepository deactivationRepository;
    private final UserRepository userRepository;
    private final SupplierRepository supplierRepository;

    private final SupplierService supplierService;

    private final ProductMapper productMapper;
    private final ProductPriceReductionMapper productPriceReductionMapper;
    private final DeactivationMapper deactivationMapper;
    private final SupplierMapper supplierMapper;

    Logger logger = Logger.getLogger("com.bitbox.catalogManager");


    @Transactional
    public List<ProductDTO> getProducts(){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String loggedUser = authentication.getName();
        if (!loggedUser.equals("anonymousUser")){
            if (userRepository.findByName(loggedUser).get().getRole().equals("ADMIN")){
                Collection<Product> products = (Collection<Product>) productRepository.findAll();
                return new ArrayList<>(productMapper.toDTO(products));
            }
        }
        List<ProductDTO> result = getActiveProducts();
        return result;

    }

    @Transactional
    public List<ProductDTO> getActiveProducts(){

        Collection<Product> result = productRepository.findAllByState(StateEnum.ACTIVO);
        return new ArrayList<>(productMapper.toDTO(result));

    }

    @Transactional
    public ProductDTO getProduct(Long id){

        Product entity = productRepository.findById(id).get();
        ProductDTO dto = productMapper.toDTO(entity);
        return dto;

    }

    @Transactional
    public void createProduct(ProductDTO newProduct) throws RuntimeException{

        if (newProduct.getId() != null){
            if (productRepository.existsById(newProduct.getId())){
                throw new RuntimeException("Product already exist");
            }
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String loggedUser = authentication.getName();
        User user = userRepository.findByName(loggedUser).get();
        Product product = productMapper.toEntity(newProduct);
        product.setCreator(user);
        product.setState(StateEnum.ACTIVO);
        productRepository.saveAndFlush(product);

    }

    @Transactional
    public ProductDTO editProduct(@Nonnull ProductDTO newProduct){

        try {
            Product product = productRepository.getReferenceById(newProduct.getId());

            if (newProduct.getProductName()!=null){
                product.setProductName(newProduct.getProductName());
            }
            if (newProduct.getDescription() != null){
                product.setDescription(newProduct.getDescription());
            }
            if (newProduct.getUnitPrice() != null && newProduct.getUnitPrice() > 0){
                product.setUnitPrice(newProduct.getUnitPrice());
            }
            if (newProduct.getProductPricesReduction() != null){
                product.getProductPricesReduction().addAll(productPriceReductionMapper.toEntity(newProduct.getProductPricesReduction()));
            }

            productRepository.saveAndFlush(product);
            return productMapper.toDTO(product);
        }catch (Exception e){
            logger.warning("There wa a problem. The item could not be edited: " + e);
            e.printStackTrace();
            throw new RuntimeException(e);
        }

    }

    @Transactional
    public void deleteProduct(Long id) throws RuntimeException{

        if (productRepository.existsById(id)){
            productRepository.deleteById(id);
        }else{
            throw new RuntimeException("Product doesn't exist");
        }
    }

    @Transactional
    public ProductDTO addPriceReduction(PriceReductionDTO priceReduction, ProductPriceReductionDTO productPriceReduction){
        return null;
        //TODO
    }

    @Transactional
    public boolean exists(Long id) {

        return productRepository.existsById(id);

    }

    @Transactional
    public ProductDTO deactivateProduct(Long id, String reason){

        Product product = productRepository.findById(id).get();

        if (product.getState().equals(StateEnum.INACTIVO)){
            logger.info("The Product is not active");
        }else {
            product.setState(StateEnum.INACTIVO);

            Deactivation deactivation = new Deactivation();
            deactivation.setReason(reason);
            deactivation.setProduct(product);

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String loggedUser = authentication.getName();
            User user = userRepository.findByName(loggedUser).get();
            deactivation.setDeactivatedBy(user);
            deactivationRepository.saveAndFlush(deactivation);

            user.getDeactivations().add(deactivation);
            userRepository.saveAndFlush(user);

            product.setDeactivation(deactivation);
            productRepository.saveAndFlush(product);
        }

        return productMapper.toDTO(product);
    }

    public ProductDTO activateProduct(Long id) throws RuntimeException{

        try {
            Product product = productRepository.findById(id).get();
            product.setState(StateEnum.ACTIVO);
            Deactivation deactivation = product.getDeactivation();
            product.setDeactivation(null);
            deactivationRepository.delete(deactivation);
            productRepository.saveAndFlush(product);
            return productMapper.toDTO(product);
        }catch (Exception e){
            logger.warning("It wasn't possible to re activate the Product: " + e);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Transactional
    public ProductDTO addSupplier(Long id, SupplierDTO supplier) throws RuntimeException{

        try{

            Supplier supplierEntity = supplierRepository.findById(supplier.getId()).get();

            if (supplierEntity == null){
                throw new RuntimeException("The selected Supplier doesn't exist");
            }

            Product product = productRepository.findById(id).get();
            Set<Supplier> suppliers = product.getSuppliers();

            if (suppliers==null){
                suppliers = new HashSet<>();
            }

            suppliers.add(supplierEntity);
            supplierEntity.getSuppliedProducts().add(product);
            supplierRepository.saveAndFlush(supplierEntity);
            productRepository.saveAndFlush(product);
            return productMapper.toDTO(product);

        }catch (Exception e){
            logger.warning("It wasn't possible to add the supplier to the Product: " + e);
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Transactional
    public List<ProductDTO> getSuppliedProducts(Long id){
        Collection<Product> productSuppliers = productRepository.findAllBySuppliersId(id);
        if (productSuppliers == null || productSuppliers.isEmpty()){
            return new ArrayList<ProductDTO>();
        }
        return new ArrayList<ProductDTO>(productMapper.toDTO(productSuppliers));
    }
}
