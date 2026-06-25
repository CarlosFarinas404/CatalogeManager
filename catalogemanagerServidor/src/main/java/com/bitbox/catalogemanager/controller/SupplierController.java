package com.bitbox.catalogemanager.controller;

import com.bitbox.catalogemanager.dtos.ProductDTO;
import com.bitbox.catalogemanager.dtos.SupplierDTO;
import com.bitbox.catalogemanager.model.Supplier;
import com.bitbox.catalogemanager.repository.SupplierRepository;
import com.bitbox.catalogemanager.service.ProductService;
import com.bitbox.catalogemanager.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/supplier")
@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
public class SupplierController {

    private final SupplierService supplierService;

    Logger logger = Logger.getLogger("com.bitbox.catalogManager.ServiceController");

    public SupplierController(SupplierService supplierService) {

        this.supplierService = supplierService;

    }

    @GetMapping("/all")
    public ResponseEntity<List<SupplierDTO>> getSuppliers(){
        try {
            return ResponseEntity.ok(supplierService.getSuppliers());
        }catch (Exception e){
            logger.warning("There was some problem to recover Suppliers");
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierDTO> getSupplier(@PathVariable Long id){
        try{
            SupplierDTO supplier = supplierService.getSupplier(id);
            return ResponseEntity.ok(supplier);
        }catch (RuntimeException e){
            logger.warning("There was some problem to recover the Supplier");
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/")
    public ResponseEntity<SupplierDTO> createSupplier(@RequestBody SupplierDTO newSupplier){
        if (newSupplier.getSupplierName() == null || newSupplier.getCountry()==null){
            return ResponseEntity.badRequest().build();
        }
        try{
            supplierService.addSupplier(newSupplier);
            return ResponseEntity.status(201).build();
        }catch (RuntimeException e){
            logger.warning("There was a problem create the Supplier");
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/")
    public ResponseEntity<SupplierDTO> editSupplier(@RequestBody SupplierDTO supplier){

        try{
            SupplierDTO editedSupplier = supplierService.editSupplier(supplier);
            return ResponseEntity.ok(editedSupplier);
        }catch (RuntimeException e){
            logger.warning("There was some problem to recover the Supplier");
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SupplierDTO> deleteSupplier(@PathVariable Long id){

        try {
            supplierService.deleteSupplier(id);
            return ResponseEntity.ok().build();
        }catch (Exception e){
            logger.warning("The supplier could not been deleted");
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<List<SupplierDTO>> getSupplierByProduct(@PathVariable Long id){

        try {
            return ResponseEntity.ok(supplierService.getSupplierOf(id));
        }catch (Exception e){
            logger.warning("The supplier could not been found");
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }

    }

}
