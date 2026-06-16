package com.bitbox.catalogemanager.controller;

import com.bitbox.catalogemanager.CatalogemanagerApplication;
import com.bitbox.catalogemanager.dtos.UserDTO;
import com.bitbox.catalogemanager.security.JwtUtils;
import com.bitbox.catalogemanager.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final Logger logger;
    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final JwtUtils jwtUtils;

    public AuthController(AuthenticationManager authenticationManager, UserService usuarioService, JwtUtils jwtUtils) {
        this.authenticationManager = authenticationManager;
        this.userService = usuarioService;
        this.jwtUtils = jwtUtils;
        logger = Logger.getLogger(CatalogemanagerApplication.class.getName());
    }

    @PostMapping("/register")
    public ResponseEntity<UserDTO> registrarUsuario(@RequestBody UserDTO userDTO){
        try {
            logger.info("====>>>"+userDTO.getName());
            UserDTO newUser = userService.registerUser(userDTO);
            return new ResponseEntity<>(newUser, HttpStatus.CREATED);
        }catch (IllegalArgumentException ie){
            logger.info("Not allowed register because the user" + userDTO.getEmail() +
                    "already exists or one of the mandatory data is not completed \n" + ie);
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> autenticarUsuario(@RequestBody UserDTO loginRequest){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication.getName());
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("token", jwt);
        respuesta.put("type", "Bearer");
        return ResponseEntity.ok(respuesta);
    }

}
