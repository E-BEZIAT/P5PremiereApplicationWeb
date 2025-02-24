package com.example.p5premiereapplicationweb.controller;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.service.SafetyNetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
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
@RequestMapping("/firestation")
public class FireStationController {

    private final SafetyNetService safetyNetService;

    @Lazy
    @Autowired
    public FireStationController(SafetyNetService safetyNetService) {
        this.safetyNetService = safetyNetService;
    }

    @GetMapping
    public Map<String, Object> getPersonsByStation(@RequestParam int stationNumber) {
        List<Person> persons = safetyNetService.getPersonsWithFireStations(stationNumber); //Récupère la liste de person associé à la FS (via le numéro de station)
        List<Map<String, String>> personsList = new ArrayList<>();
        //List<Map<String, String>> adultsList = new ArrayList<>();
        //List<Map<String, String>> childrenList = new ArrayList<>();
        List<Person> childrenList = persons.stream().filter(p -> safetyNetService.getAge(p.getFirstName(),p.getLastName())<18).toList();
        List<Person> adultsList = persons.stream().filter(p -> safetyNetService.getAge(p.getFirstName(),p.getLastName())>18).toList();
        int adultsCount = 0;
        int childrenCount = 0;

        for (Person person : persons) {
            Map<String, String> personMap = new HashMap<>(); //Map va stocker les info de person
            personMap.put("firstName", person.getFirstName());
            personMap.put("lastName", person.getLastName());
            personMap.put("address", person.getAddress());
            personMap.put("phone", person.getPhone());

            int age = safetyNetService.getAge(person.getFirstName(), person.getLastName()); //Utilise getAge pour récupérer l'age des person
            if (age > 18) { //Si +18 ans alors adulte, sinon enfant
                adultsCount++;
            }
            else {
                childrenCount++;
            }

            personsList.add(personMap); //ajout de person et une liste de person

            }

        Map<String, Object> personsByStation = new HashMap<>(); //Map contient la liste de person (enfant et adulte) et le nb d'enfant et adulte
        personsByStation.put("adultsCount", adultsCount);
        personsByStation.put("adultsList", adultsList);
        personsByStation.put("childrenCount", childrenCount);
        personsByStation.put("childrenList", childrenList);
        personsByStation.put("personsList", personsList);

        return personsByStation;
        }

    }

