package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.parameter.PersonParameter;
import com.example.p5premiereapplicationweb.model.response.PersonInfoLastNameResponseDTO;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonController {

    private final PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/personInfolastName={lastName}")
    public List<PersonInfoLastNameResponseDTO> getPersonInfoLastName(@PathVariable String lastName) {
        return personService.getListOfInfoFromLastName(lastName);
    }

    @PostMapping("/person")
    public ResponseEntity<String> addPerson(@RequestBody PersonParameter person) {
        personService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body("Personne ajoutée avec succès");
    }

    @PatchMapping("/person")
    public void updatePerson(@RequestBody PersonParameter person) {
        personService.updatePerson(person);
    }

    @DeleteMapping("/person")
    public void deletePerson(@RequestParam String firstName, @RequestParam String lastName) {
        personService.deletePerson(firstName, lastName);
    }
}
