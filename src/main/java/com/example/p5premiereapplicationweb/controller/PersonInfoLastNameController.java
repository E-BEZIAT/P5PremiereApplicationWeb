package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.response.PersonInfoLastNameResponseDTO;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonInfoLastNameController {

    private final PersonService personService;

    @Autowired
    public PersonInfoLastNameController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/personInfolastName={lastName}")
    public List<PersonInfoLastNameResponseDTO> getPersonInfoLastName(@PathVariable String lastName) {
        return personService.getListOfInfoFromLastName(lastName);
    }

}
