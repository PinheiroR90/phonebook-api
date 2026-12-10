package com.phone_api.services;

import com.phone_api.dto.RequestContactDTO;
import com.phone_api.dto.ResponseContactDTO;
import com.phone_api.entities.Contact;
import com.phone_api.exceptions.ContactNotFoundException;
import com.phone_api.repositories.ContactRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ContactServiceTest {

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ContactService contactService;

    @Test
    void shouldCreateContactSuccessfully(){
        RequestContactDTO requestDTO = new RequestContactDTO(
                "João",
                "joao@email.com",
                "85999999999");


        UUID id = requestDTO.toEntity().getId();
        Contact savedContact = new Contact(
                id,
                "João",
                "joao@email.com",
                "85999999999"
        );

        when(contactRepository.save(
                org.mockito.ArgumentMatchers.any(Contact.class)
        )).thenReturn(savedContact);

        ResponseContactDTO responseDTO = contactService.create(requestDTO);

        assertNotNull(responseDTO);
        assertEquals(id, responseDTO.id());
        assertEquals("João", responseDTO.name());
        assertEquals("joao@email.com", responseDTO.email());
        assertEquals("85999999999", responseDTO.phone());

        verify(contactRepository).save(
                org.mockito.ArgumentMatchers.any(Contact.class)
        );
    }

    @Test
    void shouldFindContactById(){
        Contact contact = new Contact(UUID.randomUUID(),"Marco","marco@email.com","85988887777");

        UUID id = contact.getId();

        when(contactRepository.findById(id))
                .thenReturn(java.util.Optional.of(contact));

        ResponseContactDTO resposne = contactService.findId(id);

        assertEquals(id, resposne.id());
        assertEquals("Marco", resposne.name());
        assertEquals("marco@email.com", resposne.email());
        assertEquals("85988887777", resposne.phone());

        verify(contactRepository).findById(id);
    }

    @Test
    void shouldThrowExceptionWhenContactDoesNotExist(){
        UUID  invalidId = UUID.randomUUID();
        when(contactRepository.findById(invalidId))
                .thenReturn(java.util.Optional.empty());
        assertThrows(ContactNotFoundException.class,() -> contactService.findId(invalidId));

        verify(contactRepository).findById(invalidId);
    }

    @Test
    void souldUpdatecontactSuccessfully(){
        UUID id = UUID.randomUUID();
        Contact existsContact =
                new Contact(id,"Robson","robson@api.com","85996406183");

        RequestContactDTO dto = new RequestContactDTO(
                "Robson Pinheiro",
                "robsonpinheiro@email.com",
                "85927364620"
        );

        when(contactRepository.findById(id))
                .thenReturn(java.util.Optional.of(existsContact));

        when(contactRepository.save(existsContact))
                .thenReturn(existsContact);

        ResponseContactDTO response = contactService.updateContact(id,dto);

        assertEquals(id, response.id());
        assertEquals("Robson Pinheiro", response.name());
        assertEquals("robsonpinheiro@email.com", response.email());
        assertEquals("85927364620", response.phone());

        verify(contactRepository).findById(id);
        verify(contactRepository).save(existsContact);
    }

    @Test
    void shouldDeleteContactSuccessfully(){
        final UUID id = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");

        Contact contact =
                new Contact(id,"Robson","robson@api.com","85996406183");

        when(contactRepository.findById(id)).thenReturn(Optional.of(contact));

        contactService.deleteContact(id);

        verify(contactRepository).findById(id);
        verify(contactRepository).delete(contact);
    }
    @Test
    void shouldThrowExceptionWhenDeletingNonexistentContact(){
        UUID id = UUID.randomUUID();
        when(contactRepository.findById(id))
                .thenReturn(java.util.Optional.empty());

        assertThrows(ContactNotFoundException.class,
                () -> contactService.deleteContact(id));

        verify(contactRepository).findById(id);
        verify(contactRepository, never()).delete(org.mockito.ArgumentMatchers.any(Contact.class));
    }
}
