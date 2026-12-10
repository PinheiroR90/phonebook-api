package com.phone_api.controllers;

import com.phone_api.dto.RequestContactDTO;
import com.phone_api.dto.ResponseContactDTO;
import com.phone_api.entities.Contact;
import com.phone_api.exceptions.ContactNotFoundException;
import com.phone_api.services.ContactService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ContactController.class)
public class ContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ContactService contactService;

    @Test
    void shouldCreateContactSuccessfully() throws Exception {
        UUID id = UUID.randomUUID();
        when(contactService.create(any(RequestContactDTO.class)))
                .thenReturn(new ResponseContactDTO(
                        id,
                        "Robson",
                        "robson@email.com",
                        "85999999999"
                ));

        mockMvc.perform(post("/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                            "name": "Robson",
                            "email": "robson@email.com",
                            "phone": "85999999999"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.name").value("Robson"))
                .andExpect(jsonPath("$.email").value("robson@email.com"))
                .andExpect(jsonPath("$.phone").value("85999999999"));
    }

    @Test
    void shouldReturnAllContacts() throws Exception {

        UUID idUm = UUID.randomUUID();
        UUID idDois = UUID.randomUUID();
        when(contactService.findallContatcts()).thenReturn(List.of(
                new ResponseContactDTO(
                        idUm,
                        "Robson",
                        "robson@email.com",
                        "85999999999"
                ),
                new ResponseContactDTO(
                        idDois,
                        "Joao",
                        "joao@email.com",
                        "85988888888"
                )
        ));

        mockMvc.perform(get("/contacts").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Robson"))
                .andExpect(jsonPath("$[1].name").value("Joao"));
    }

    @Test
    void shouldReturnContactById() throws Exception{
        UUID id = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
        when(contactService.findId(id)).thenReturn(new ResponseContactDTO(
                id,
                "Marco Peidaozinho",
                "peidao@email.com",
                "85988888888"
        ));

        mockMvc.perform(get("/contacts/"+id).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.name").value("Marco Peidaozinho"))
                .andExpect(jsonPath("$.email").value("peidao@email.com"))
                .andExpect(jsonPath("$.phone").value("85988888888"));
    }

    @Test
    void shouldReturn404WhenContactDoesNotExist() throws Exception{
        UUID id = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");

        when(contactService.findId(id)).thenThrow(new ContactNotFoundException(
                "Contato não encontrado"
        ));

        mockMvc.perform(get("/contacts/" +id))
                .andExpect(status().isNotFound())
                .andExpect(content().json("{'title':'Contato não encontrado'}"));
    }

    @Test
    void shouldReturn400WhenNameIsInvalid() throws Exception{

        mockMvc.perform(post("/contacts").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                           "name":"",
                           "email":"robson@api.com",
                           "phone":"85988888888"
                        }
                        """
                ))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldUpdateContactSuccessfully() throws Exception{
        UUID id = UUID.randomUUID();

        when(contactService.updateContact(eq(id),any(RequestContactDTO.class)))
                .thenReturn(new ResponseContactDTO(
                        id,
                        "Robson",
                        "robson@api.com",
                        "85988888888"
                ));
        mockMvc.perform(put("/contacts/"+id).contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        "id": "%s",
                        "name": "Robson",
                        "email": "robson@api.com",
                        "phone": "85988888888"
                        }
                        """.formatted(id.toString())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.name").value("Robson"))
                .andExpect(jsonPath("$.email").value("robson@api.com"))
                .andExpect((jsonPath("$.phone").value("85988888888")));
    }

    @Test
    void shouldDeleteContactSuccessfully() throws Exception{
        UUID id  =  UUID.randomUUID();
        mockMvc.perform(delete("/contacts/"+id))
                .andExpect(status().isNoContent());
        verify(contactService).deleteContact(id);
    }
}
