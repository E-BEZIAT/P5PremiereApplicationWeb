package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.parameter.PersonParameter;
import com.example.p5premiereapplicationweb.model.response.ChildAlertResponseDTO;
import com.example.p5premiereapplicationweb.model.response.CommunityEmailResponseDTO;
import com.example.p5premiereapplicationweb.model.response.FireResponseDTO;
import com.example.p5premiereapplicationweb.model.response.PersonInfoLastNameResponseDTO;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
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

    @GetMapping("/childAlert")
    public List<ChildAlertResponseDTO> getChildByAddress(@RequestParam String address) {
        return personService.getListOfChildAlerts(address);
    }

    @GetMapping("/communityEmail")
    public CommunityEmailResponseDTO getCommunityEmail(@RequestParam String city) {
        return personService.getAllEmailsFromCity(city);
    }

    @GetMapping("/fire")
    public List<FireResponseDTO> getPersonsInformationsByAddress(@RequestParam String address) {
        return personService.getPersonsAndInformationsForAddress(address);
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
