package com.bitbox.catalogemanager.service;

import com.bitbox.catalogemanager.dtos.PriceReductionDTO;
import com.bitbox.catalogemanager.dtos.ProductDTO;
import com.bitbox.catalogemanager.dtos.ProductPriceReductionDTO;
import com.bitbox.catalogemanager.dtos.UserDTO;
import com.bitbox.catalogemanager.mappers.PriceReductionMapper;
import com.bitbox.catalogemanager.mappers.ProductMapper;
import com.bitbox.catalogemanager.mappers.ProductPriceReductionMapper;
import com.bitbox.catalogemanager.model.PriceReduction;
import com.bitbox.catalogemanager.model.ProductPriceReduction;
import com.bitbox.catalogemanager.repository.PriceReductionRepository;
import com.bitbox.catalogemanager.repository.ProductPriceReductionRepository;
import com.bitbox.catalogemanager.repository.ProductRepository;
import jakarta.annotation.Nonnull;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class ProductPriceReductionService {

    private final PriceReductionRepository priceReductionRepository;
    private final ProductPriceReductionRepository productPriceReductionRepository;

    private final PriceReductionMapper priceReductionMapper;
    private final ProductPriceReductionMapper productPriceReductionMapper;
    private final ProductMapper productMapper;

    private final Logger logger = Logger.getLogger("com.bitbox.catalogemanager.service.PriceReductionService");

    @Transactional
    public PriceReductionDTO getPriceReductionFromProductId(Long productID, LocalDate date){
        List<ProductPriceReduction> productPriceReductions = productPriceReductionRepository.findReferenceByProductId(productID);
        for(ProductPriceReduction productPriceReduction : productPriceReductions){
            if (productPriceReduction.getStartDate().isBefore(date)
                    && productPriceReduction.getEndDate().isAfter(date)){
                return priceReductionMapper.toDTO(productPriceReduction.getPriceReduction());
            }
        }
        return null;
    }

    @Transactional
    public List<ProductDTO> getReducedProduct(LocalDate date){

        List<ProductPriceReduction> productPriceReductions = productPriceReductionRepository.findAll();
        List<ProductDTO> products = new ArrayList<>();

        for(ProductPriceReduction productPriceReduction : productPriceReductions){

            if (productPriceReduction.getStartDate().isBefore(date)
                    && productPriceReduction.getEndDate().isAfter(date)){

                products.add(productMapper.toDTO(productPriceReduction.getProduct()));

            }

        }

        return products;

    }

    @Transactional
    public PriceReductionDTO createPriceReduction(PriceReductionDTO priceReductionDTO) throws RuntimeException{

        if (priceReductionDTO.getReductionPercent()>0 && priceReductionDTO.getReductionPercent()<1){
            PriceReduction priceReduction = priceReductionMapper.toEntity(priceReductionDTO);
            priceReductionRepository.saveAndFlush(priceReduction);
            return priceReductionMapper.toDTO(priceReduction);

        }
        throw new RuntimeException("Reduction percent is wrong");
    }

    @Transactional
    public ProductPriceReductionDTO createProductPriceReduction(
            ProductPriceReductionDTO productPriceReductionDTO) throws RuntimeException{

        try {
            if(productPriceReductionDTO.getProduct()!=null){
                validateProductPriceReduction(productPriceReductionDTO);
            }
        }catch (RuntimeException e){
            e.printStackTrace();
            return null;
        }


        PriceReductionDTO priceReductionDTO = createPriceReduction(productPriceReductionDTO.getPriceReduction());
        productPriceReductionDTO.setPriceReduction(priceReductionDTO);
        ProductPriceReduction productPriceReduction = productPriceReductionMapper.toEntity(productPriceReductionDTO);
        productPriceReductionRepository.saveAndFlush(productPriceReduction);
        return productPriceReductionMapper.toDTO(productPriceReduction);

    }

    private List<ProductPriceReduction> validateProductPriceReduction(ProductPriceReductionDTO productPriceReductionDTO)
            throws RuntimeException{

        List<ProductPriceReduction> productPriceReductionsByProduct = productPriceReductionRepository
                .findReferenceByProductId(productPriceReductionDTO.getProduct().getId());

        if(productPriceReductionsByProduct !=null && !productPriceReductionsByProduct.isEmpty()){

            for(ProductPriceReduction ppr : productPriceReductionsByProduct){

                if (conflict(ppr, productPriceReductionDTO)){
                    throw new RuntimeException("There is a dates conflict");
                }

            }

        }

        return productPriceReductionsByProduct;

    }

    private boolean conflict(@Nonnull ProductPriceReduction ppr, @Nonnull ProductPriceReductionDTO pprDTO) {

        if (pprDTO.getStartDate().isAfter(ppr.getEndDate()) || pprDTO.getEndDate().isBefore(ppr.getStartDate())){
            return false;
        }
        return true;

    }

    @Transactional
    public List<ProductPriceReductionDTO> getPriceReduction() {

        try{
            Collection<ProductPriceReduction> discounts = productPriceReductionRepository.findAll();
            Collection<ProductPriceReductionDTO> discountsdto = productPriceReductionMapper.toDTO(discounts);
            List<ProductPriceReductionDTO> reductions = new ArrayList<ProductPriceReductionDTO>(discountsdto);
            return reductions;

        }catch (Exception e){
            logger.warning("It wasn't possible to recover Discounts");
            throw new RuntimeException("It wasn't possible to recover Discounts");
        }

    }
}
