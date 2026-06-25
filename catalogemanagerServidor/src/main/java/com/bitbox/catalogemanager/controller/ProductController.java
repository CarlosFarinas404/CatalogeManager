package com.bitbox.catalogemanager.controller;

import com.bitbox.catalogemanager.dtos.*;
import com.bitbox.catalogemanager.enums.StateEnum;
import com.bitbox.catalogemanager.service.ProductService;
import jakarta.annotation.Nonnull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/product")
@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
public class ProductController {

    private final ProductService productService;

    Logger logger = Logger.getLogger("com.bitbox.catalogManager.ProductController");

    public ProductController(ProductService productService) {

        this.productService = productService;

    }

    @GetMapping("/all")
    @PreAuthorize("permitAll()")
    public ResponseEntity<List<ProductDTO>> getProducts(){
        try {
            List<ProductDTO> products = new ArrayList<ProductDTO>();
            products = productService.getProducts();
            return ResponseEntity.ok(products);
        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.internalServerError().eTag(e.getMessage()).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable Long id){

        if (!productService.exists(id)){
            return ResponseEntity.status(404).build();
        }
        try {

            ProductDTO product = productService.getProduct(id);
            if(product == null){
                return ResponseEntity.status(404).build();
            }
            return ResponseEntity.ok(product);

        }catch(Exception e){

            e.printStackTrace();
            return ResponseEntity.internalServerError().eTag(e.getMessage()).build();

        }


    }

    @PostMapping("/")
    public ResponseEntity<ProductDTO> createProduct(@Nonnull @RequestBody ProductDTO product){

        if (product!=null && product.getProductName() != null && product.getUnitPrice() > 0){
            try {
                productService.createProduct(product);
                return ResponseEntity.status(201).build();
            } catch (RuntimeException e) {
                e.printStackTrace();
                return ResponseEntity.internalServerError().build();
            }
        }
        return ResponseEntity.badRequest().build();

    }

    @PutMapping("/")
    public ResponseEntity<ProductDTO> editProduct(@RequestBody ProductDTO product){

        if (product!=null && product.getId() != null){
            if(productService.exists(product.getId())){
                try {
                    ProductDTO reult = productService.editProduct(product);
                    return ResponseEntity.ok(reult);
                }catch (RuntimeException e){
                    e.printStackTrace();
                    return ResponseEntity.internalServerError().build();
                }
            }
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.badRequest().build();

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDTO> deleteProduct(@PathVariable Long id){
        if(!productService.exists(id)){
            return ResponseEntity.status(404).build();
        }
        try{
            productService.deleteProduct(id);
            return ResponseEntity.ok().build();
        }catch (RuntimeException e){
            logger.warning("Wasn't possible to delete the product");
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/deactivate/{id}")
    public ResponseEntity<ProductDTO> deactivateProduct(@PathVariable Long id, @RequestBody DeactivationDTO reason){
        if(!productService.exists(id)){
            return ResponseEntity.status(404).build();
        }
        try{
            ProductDTO deactivated = productService.deactivateProduct(id, reason.getReason());
            return ResponseEntity.ok(deactivated);
        }catch (RuntimeException e){
            logger.warning("Wasn't possible to deactivate the product");
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/activate/{id}")
    public ResponseEntity<ProductDTO> activateProduct(@PathVariable Long id){
        if(!productService.exists(id)){
            return ResponseEntity.status(404).build();
        }

        ProductDTO activated = productService.getProduct(id);
        if(activated.getState().equals(StateEnum.ACTIVO)){
            return ResponseEntity.ok(activated);
        }

        try{
            activated = productService.activateProduct(id);
            return ResponseEntity.ok(activated);
        }catch (RuntimeException e){
            logger.warning("Wasn't possible to deactivate the product");
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/addSupplier/{id}")
    public ResponseEntity<ProductDTO> addSupplier(@PathVariable Long id, @RequestBody SupplierDTO supplier){

        if (!productService.exists(id)){
            return ResponseEntity.status(404).build();
        }
        try{
            return ResponseEntity.ok(productService.addSupplier(id, supplier));
        }catch (RuntimeException e){
            return ResponseEntity.internalServerError().build();
        }

    }

    @PutMapping("/addPriceReduction/{id}")
    public ResponseEntity<ProductDTO> addPriceReduction(@PathVariable Long id, @RequestBody ProductPriceReductionDTO productpPiceReduction){

        if (!productService.exists(id)){
            return ResponseEntity.status(404).build();
        }
        if (productpPiceReduction.getPriceReduction().getReductionPercent()<=0 || productpPiceReduction.getPriceReduction().getReductionPercent()>=1){
            return ResponseEntity.badRequest().build();
        }
        try{

            return ResponseEntity.ok(productService.addPriceReduction
                    (productpPiceReduction.getPriceReduction(), productpPiceReduction));

        }catch (RuntimeException e){
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/supplier/{id}")
    public ResponseEntity<List<ProductDTO>> getSuppliedProducts(@PathVariable Long id){

        try {
            return ResponseEntity.ok(productService.getSuppliedProducts(id));
        }catch (Exception e){
            logger.warning("There was a problem recovering Products");
            return ResponseEntity.internalServerError().build();
        }

    }

}
