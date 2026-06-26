package com.bitbox.catalogemanager.service;

import com.bitbox.catalogemanager.model.Product;
import com.bitbox.catalogemanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public void getActions() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String loggedUser = authentication.getName();
        if (!loggedUser.equals("anonymousUser")) {
            String role = userRepository.findByName(loggedUser).get().getRole();
            if (role.equals("ADMIN")) {

            }else if (role.equals("USER")){

            }
        }else {

        }
    }
}