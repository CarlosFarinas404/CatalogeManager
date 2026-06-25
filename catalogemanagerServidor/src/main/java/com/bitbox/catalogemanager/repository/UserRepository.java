package com.bitbox.catalogemanager.repository;

import com.bitbox.catalogemanager.enums.StateEnum;
import com.bitbox.catalogemanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByName(String name);

    boolean existsByEmail(String email);

    boolean existsByName(String userName);

    Collection<User> findAllByState(StateEnum stateEnum);

}
