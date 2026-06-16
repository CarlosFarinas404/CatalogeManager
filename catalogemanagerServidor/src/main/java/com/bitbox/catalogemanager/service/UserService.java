package com.bitbox.catalogemanager.service;

import com.bitbox.catalogemanager.dtos.ProductDTO;
import com.bitbox.catalogemanager.dtos.UserDTO;
import com.bitbox.catalogemanager.enums.StateEnum;
import com.bitbox.catalogemanager.mappers.ProductMapper;
import com.bitbox.catalogemanager.mappers.UserMapper;
import com.bitbox.catalogemanager.model.User;
import com.bitbox.catalogemanager.repository.ProductRepository;
import com.bitbox.catalogemanager.repository.UserRepository;
import jakarta.annotation.Nonnull;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    private final UserMapper userMapper;
    private final ProductMapper productMapper;

    @Transactional
    public List<UserDTO> getusers(){
        List<User> users = userRepository.findAll();
        if (users == null){
            throw new RuntimeException("It wasn't possible to recover the user List from DB");
        }
        return (List<UserDTO>) userMapper.toDTO(users);
    }

    @Transactional
    public UserDTO getUser(Long id){
        User user = userRepository.findById(id).get();
        return userMapper.toDTO(user);
    }

    @Transactional
    public List<ProductDTO> getCreatedProducts(Long creatorId){
        Collection<ProductDTO> productDTOS = productMapper.toDTO(productRepository.findAllByCreatorId(creatorId));
        return new ArrayList<>(productDTOS);
    }

    @Transactional
    public UserDTO edtiUser(@Nonnull UserDTO user) throws RuntimeException{
        if (userRepository.existsById(user.getId())){
            User newUserEntity = userMapper.toEntity(user);
            userRepository.saveAndFlush(newUserEntity);
            return userMapper.toDTO(userRepository.getById(user.getId()));
        }else{
            throw new RuntimeException("That user doesn't exist");
        }
    }

    @Transactional
    public void deleteUser(Long iD) throws RuntimeException{
        if (userRepository.existsById(iD)){
            User user = userRepository.findById(iD).get();
            user.setState(StateEnum.INACTIVO);
        }else {
            throw new RuntimeException("That user doesn't exist");
        }
    }

    //Security Service Methods

    @Override
    public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {

        return userRepository.findByName(name) // Busca en tu repositorio por email
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con el nombre: " + name));

    }

    @Transactional
    public UserDTO registerUser(UserDTO dto) throws IllegalArgumentException{

        if (userRepository.existsByEmail(dto.getEmail())){
            throw new IllegalArgumentException("The used email already exists");
        } else if (userRepository.existsByName(dto.getName())){
            throw new IllegalArgumentException("The used email already exists");
        } else if (dto.getPassword() == null || dto.getName() == null || dto.getEmail() == null) {
            throw new IllegalArgumentException("The user information is not completed");
        }

        User user = new User(); //Better to initilaze the instance because I don't know how it will perform with the ID
        user.setEmail(dto.getEmail());
        user.setName(dto.getName());
        user.setState(StateEnum.ACTIVO);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());
        User savedUser = userRepository.saveAndFlush(user);
        UserDTO result = userMapper.toDTO(savedUser);
        result.setPassword(null);
        return result;

    }

}
