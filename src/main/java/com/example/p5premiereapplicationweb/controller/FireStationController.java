package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.response.FireStationResponseDTO;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/firestation")
public class FireStationController {

    private final PersonService personService;

    @Lazy
    @Autowired
    public FireStationController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping
    public FireStationResponseDTO getPersonsByStation(@RequestParam int stationNumber) {
        return personService.getPeopleByFireStationWithAdultAndChildCount(stationNumber);
    }
}

