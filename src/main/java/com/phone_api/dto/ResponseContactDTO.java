package com.phone_api.dto;

import com.phone_api.entities.Contact;

import java.util.UUID;

public record ResponseContactDTO(UUID id, String name, String email, String phone) {
    public static ResponseContactDTO from(Contact contact){
        return new ResponseContactDTO(
                contact.getId(),
                contact.getName(),
                contact.getEmail(),
                contact.getPhone()
        );
    }
}
