package com.phone_api.repositories;

import com.phone_api.dto.ResponseContactDTO;
import com.phone_api.entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContactRepository extends JpaRepository<Contact, UUID> {

    boolean existsByEmailIgnoreCase(String email);
    boolean existsByPhone(String phone);
    Optional<ResponseContactDTO> findByEmail(String email);
}
