package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.parameter.FireStationParameter;
import com.example.p5premiereapplicationweb.model.response.FireStationResponseDTO;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class FireStationController {

    private final PersonService personService;
    private final FireStationService fireStationService;


    @Autowired
    public FireStationController(PersonService personService, FireStationService fireStationService) {
        this.personService = personService;
        this.fireStationService = fireStationService;
    }

    @GetMapping("/firestation")
    public FireStationResponseDTO getPersonsByStation(@RequestParam int stationNumber) {
        return personService.getPeopleByFireStationWithAdultAndChildCount(stationNumber);
    }

    @PatchMapping("/firestation")
    public void addFireStation(@RequestBody FireStationParameter fireStationParameter) {
        fireStationService.addFireStation(fireStationParameter);
    }

    @DeleteMapping("/firestation")
    public void deleteFireStation(@RequestBody FireStationParameter fireStationParameter) {
        fireStationService.deleteFireStation(fireStationParameter);
    }

    @PutMapping("/firestation")
    public void updateFireStation(@RequestBody FireStationParameter fireStationParameter) {
        fireStationService.updateFireStation(fireStationParameter);
    }
}

