package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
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

    private final SafetyNetService safetyNetService;

    @Lazy
    @Autowired
    public FireController(SafetyNetService safetyNetService) {
        this.safetyNetService = safetyNetService;
    }

    @GetMapping
    public Map<String, Object> getPersonsInformationsByAddress(@RequestParam String address) {

        List<Person> persons = safetyNetService.getPersonsWithAddress(address);
        List<Map<String, Object>> personsInformation = persons.stream()
                .map(person -> {
                    Map<String, Object> personInformation = new HashMap<>();
                    personInformation.put("firstName", person.getFirstName());
                    personInformation.put("lastName", person.getLastName());
                    personInformation.put("phone", person.getPhone());
                    personInformation.put("age", safetyNetService.getAge(person.getFirstName(), person.getLastName()));
                    personInformation.put("medicalRecord", safetyNetService.getMedicalRecordByName(person.getFirstName(), person.getLastName()));
                    int fireStationNumber = safetyNetService.getFireStationByAddress(address);
                    personInformation.put("fireStationNumber", fireStationNumber);
                    safetyNetService.getMedicalRecordByName(person.getFirstName(), person.getLastName())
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
