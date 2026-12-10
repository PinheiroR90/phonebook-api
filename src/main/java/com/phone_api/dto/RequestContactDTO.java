package com.phone_api.dto;

import com.phone_api.entities.Contact;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RequestContactDTO(
        @NotBlank(message = "O nome é obrigatório")
        @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
        String name,
        @Email(message = "Digite um email válido")
        @Column(unique = true)
        String email,
        @NotBlank(message = "O número é obrigatório")
        @Size(min = 10, max = 11, message = "O telefone deve ter 14 ou 15 caracteres")
        String phone
) {

    public Contact toEntity(){
        Contact contact = new Contact();
        contact.setName(this.name);
        contact.setEmail(this.email);
        contact.setPhone(this.phone);
        return contact;
    }
}
