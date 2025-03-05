package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.response.CommunityEmailResponseDTO;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/communityEmail")
public class CommunityEmailController {

    private final PersonService personService;

    @Autowired
    public CommunityEmailController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping
    public CommunityEmailResponseDTO getCommunityEmail(@RequestParam String city) {
        return personService.getAllEmailsFromCity(city);
    }
}
