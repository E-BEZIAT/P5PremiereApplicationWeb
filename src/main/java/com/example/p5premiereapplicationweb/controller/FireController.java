package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.example.p5premiereapplicationweb.service.PersonService;
import com.example.p5premiereapplicationweb.service.SafetyNetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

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
    public Map<String, Object> getPersonsInformationsByAddress(@RequestParam String address) {

        List<Person> persons = personService.getPersonsWithAddress(address);
        List<Map<String, Object>> personsInformation = persons.stream()
                .map(person -> {
                    Map<String, Object> personInformation = new HashMap<>();
                    personInformation.put("firstName", person.getFirstName());
                    personInformation.put("lastName", person.getLastName());
                    personInformation.put("phone", person.getPhone());
                    personInformation.put("age", personService.getAge(person.getFirstName(), person.getLastName()));
                    int fireStationNumber = fireStationService.getFireStationByAddress(address);
                    personInformation.put("fireStationNumber", fireStationNumber);
                    medicalRecordService.getMedicalRecordByName(person.getFirstName(), person.getLastName())
                            .ifPresent(medicalRecord -> {
                                personInformation.put("medicalRecord", medicalRecord.getMedicalRecord());
                            });
                    return personInformation;
                })
                .toList();

        Map<String, Object> personList = new HashMap<>();
        personList.put("address", address);
        personList.put("persons", personsInformation);

        return personList;
    }
}
