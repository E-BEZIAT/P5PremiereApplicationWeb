package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.response.FireResponseDTO;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/fire")
public class FireController {

    private final PersonService personService;
    private final FireStationService fireStationService;
    private final MedicalRecordService medicalRecordService;

    @Lazy
    @Autowired
    public FireController(PersonService personService, FireStationService fireStationService, MedicalRecordService medicalRecordService) {
        this.personService = personService;
        this.fireStationService = fireStationService;
        this.medicalRecordService = medicalRecordService;
    }

    @GetMapping
    public List<FireResponseDTO> getPersonsInformationsByAddress(@RequestParam String address) {
        return personService.getPersonsAndInformationsForAddress(address);
    }
}
