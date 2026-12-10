package com.phone_api.services;

import com.phone_api.dto.RequestContactDTO;
import com.phone_api.dto.ResponseContactDTO;
import com.phone_api.entities.Contact;
import com.phone_api.exceptions.ContactNotFoundException;
import com.phone_api.exceptions.DuplicatelException;
import com.phone_api.repositories.ContactRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository){
        this.contactRepository = contactRepository;
    }

    @Transactional
    public ResponseContactDTO create(RequestContactDTO dto){
        String existsPhone = dto.phone().replaceAll("\\D","");
        String validEmail = dto.email().trim().toLowerCase();

        if(contactRepository.existsByPhone(existsPhone)){
            throw new DuplicatelException("Número existente");
        }
        if (contactRepository.existsByEmailIgnoreCase(validEmail)){
            throw new DuplicatelException("Email já existe");
        }
        Contact newContact = dto.toEntity();
        newContact.setEmail(validEmail);
        newContact.setPhone(existsPhone);

        Contact savedContact = contactRepository.save(dto.toEntity());
        return ResponseContactDTO.from(savedContact);
    }

    public List<ResponseContactDTO> findallContatcts(){
        return contactRepository.findAll().stream().map(ResponseContactDTO::from).toList();
    }

    public ResponseContactDTO findId(UUID id){

        return ResponseContactDTO.from(contactRepository.findById(id)
                .orElseThrow(()-> new ContactNotFoundException("Usuário não encontrado.")));
    }
    public ResponseContactDTO findEmail(String email){

        return contactRepository.findByEmail(email).orElseThrow(
                () -> new ContactNotFoundException("Usuário não encontrado."));
    }

    public ResponseContactDTO updateContact(UUID id, RequestContactDTO dto){
        Contact contact = contactRepository.findById(id).orElseThrow(()->
                new ContactNotFoundException("Usuário não encontrado."));

        contact.setName(dto.name());
        contact.setEmail(dto.email());
        contact.setPhone(dto.phone());
        return ResponseContactDTO.from(contactRepository.save(contact));
    }

    public void deleteContact(UUID id){
       Contact contact =  contactRepository.findById(id).orElseThrow(
                ()->new ContactNotFoundException("Usuário não encontrado.")
        );
       contactRepository.delete(contact);
    }
}

