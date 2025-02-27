package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.service.SafetyNetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/phoneAlert")
public class PhoneAlertController {

    private final SafetyNetService safetyNetService;

    @Lazy
    @Autowired
    public PhoneAlertController(SafetyNetService safetyNetService) {
        this.safetyNetService = safetyNetService;
    }

    @GetMapping
    public Map<String, Object> getPhoneNumberByFireStation(@RequestParam int fireStation) {
        List<Person> persons = safetyNetService.getPersonsWithFireStations(fireStation);
        List<Map<String, String>> personsList = new ArrayList<>();

        for (Person person : persons) {
            Map<String, String> personMap = new HashMap<>();
            personMap.put("firstName", person.getFirstName());
            personMap.put("lastName", person.getLastName());
            personMap.put("phone", person.getPhone());

            personsList.add(personMap);
        }

        Map<String, Object> personsByStation = new HashMap<>();
        personsByStation.put("personsList", personsList);

        return personsByStation;
    }

}

