package com.bitbox.catalogemanager.controller;

import com.bitbox.catalogemanager.dtos.PriceReductionDTO;
import com.bitbox.catalogemanager.dtos.ProductDTO;
import com.bitbox.catalogemanager.dtos.ProductPriceReductionDTO;
import com.bitbox.catalogemanager.dtos.UserDTO;
import com.bitbox.catalogemanager.service.ProductPriceReductionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.method.P;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/discounts")
@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
public class PriceReductionController {

    private final ProductPriceReductionService productPriceReductionService;

    private final Logger logger = Logger.getLogger("com.bitbox.catalogemanager.controller.PriceReductionController");


    public PriceReductionController(ProductPriceReductionService productPriceReductionService) {
        this.productPriceReductionService = productPriceReductionService;
    }

    @GetMapping("/")
    public ResponseEntity<List<ProductPriceReductionDTO>> getProductPriceReductions(){

        try {
            List<ProductPriceReductionDTO> discounts = productPriceReductionService.getPriceReduction();

            if (discounts.isEmpty()){
                return ResponseEntity.status(204).build();
            }else{
                return ResponseEntity.ok(discounts);
            }

        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().build();
        }

    }

    @PostMapping("/")
    public ResponseEntity<ProductPriceReductionDTO> createProductPriceReductions(
            @RequestBody ProductPriceReductionDTO productPriceReductionDTO){

        if(productPriceReductionDTO.getPriceReduction()==null){
            logger.warning("Reduction is wrong");
            return ResponseEntity.badRequest().build();
        }

        try{

            ProductPriceReductionDTO createdReduction = productPriceReductionService.createProductPriceReduction(productPriceReductionDTO);
            if (createdReduction == null){
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity.ok(createdReduction);

        }catch (RuntimeException e) {

            return ResponseEntity.internalServerError().build();

        }
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<PriceReductionDTO> getPricereductionByProduct(@PathVariable Long id){
        try{
            PriceReductionDTO priceReductionDTO = productPriceReductionService.getPriceReductionFromProductId(id, LocalDate.now());
            if (priceReductionDTO==null){
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(priceReductionDTO);
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/product/{id}/{date}")
    public ResponseEntity<PriceReductionDTO> getPricereductionByProduct(@PathVariable Long id,@PathVariable LocalDate date){
        try{
            PriceReductionDTO priceReductionDTO = productPriceReductionService.getPriceReductionFromProductId(id, date);
            if (priceReductionDTO==null){
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(priceReductionDTO);
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{date}")
    public ResponseEntity<List<ProductDTO>> getproductsReducedByDate(@PathVariable LocalDate date){
        try {
            List<ProductDTO> result = productPriceReductionService.getReducedProduct(date);
            if (result.isEmpty()){
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(result);
        }catch (RuntimeException e){
            return ResponseEntity.internalServerError().build();
        }
    }
}
