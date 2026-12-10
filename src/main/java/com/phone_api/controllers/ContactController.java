package com.phone_api.controllers;

import com.phone_api.dto.RequestContactDTO;
import com.phone_api.dto.ResponseContactDTO;
import com.phone_api.entities.Contact;
import com.phone_api.services.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ResponseEntity<ResponseContactDTO> create(@Valid @RequestBody RequestContactDTO request){
         ResponseContactDTO dto = contactService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
  }

  @GetMapping
  public ResponseEntity<List<ResponseContactDTO>> findall(){
       List<ResponseContactDTO> ctts = contactService.findallContatcts();
       return ResponseEntity.ok(ctts);
  }

  @GetMapping("/{id}")
    public ResponseEntity<ResponseContactDTO> findId(@PathVariable UUID id){
        ResponseContactDTO contact = contactService.findId(id);
        return ResponseEntity.ok(contact);
  }
    @GetMapping("/email/{email}")
    public ResponseEntity<ResponseContactDTO> findEmail(@PathVariable String email){
        ResponseContactDTO contact = contactService.findEmail(email);
        return ResponseEntity.ok(contact);
}

  @PutMapping("/{id}")
   public ResponseEntity<ResponseContactDTO> updateContact(
           @PathVariable UUID id, @Valid @RequestBody RequestContactDTO contactUpdate){
        return ResponseEntity.ok(contactService.updateContact(id,contactUpdate));
  }

  @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable UUID id){
          contactService.deleteContact(id);
        return ResponseEntity.noContent().build();
  }
}
