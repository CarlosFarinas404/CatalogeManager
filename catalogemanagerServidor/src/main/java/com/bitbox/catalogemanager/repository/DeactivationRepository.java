package com.bitbox.catalogemanager.repository;

import com.bitbox.catalogemanager.dtos.DeactivationDTO;
import com.bitbox.catalogemanager.model.Deactivation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeactivationRepository extends JpaRepository<Deactivation, Long> {



}
