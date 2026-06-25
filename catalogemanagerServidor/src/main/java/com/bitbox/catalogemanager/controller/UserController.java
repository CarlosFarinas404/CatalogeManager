package com.bitbox.catalogemanager.controller;


import com.bitbox.catalogemanager.dtos.UserDTO;
import com.bitbox.catalogemanager.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private final UserService userService;

    private final Logger logger = Logger.getLogger("com.bitbox.catalogemanager.controller.userController");

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getUsers(){
        try {
            return ResponseEntity.ok(userService.getusers());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().build();
        }

    }

    @GetMapping("/activeUsers")
    public ResponseEntity<List<UserDTO>> getActiveUsers(){
        try {
            return ResponseEntity.ok(userService.getActiveusers());
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().build();
        }

    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<UserDTO> deleteUser(@PathVariable Long id){
        try{
            userService.deleteUser(id);
            return ResponseEntity.ok().build();
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id){
        UserDTO dto;
        try {
            dto = userService.getUser(id);
            if (dto==null){
                return ResponseEntity.status(404).build();
            }
        }catch (RuntimeException e){
            return ResponseEntity.internalServerError().build();
        }
        try {
            dto.setCreatedProducts(userService.getCreatedProducts(dto.getId()));
        }catch (RuntimeException e){
            logger.warning("The created items couldnot being loaded");
        }
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/user")
    public ResponseEntity<UserDTO> getUser(@RequestBody UserDTO newUser){
        if (newUser.getId()==null){
            return ResponseEntity.badRequest().build();
        }
        try{
            UserDTO result = userService.edtiUser(newUser);
            return ResponseEntity.ok(result);
        }catch (RuntimeException e){
            return ResponseEntity.internalServerError().build();
        }
    }
}
