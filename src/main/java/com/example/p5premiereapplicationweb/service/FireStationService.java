package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.response.FireStationResponseDTO;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.example.p5premiereapplicationweb.service.SafetyNetService.FIRE_STATIONS;

@Service
public class FireStationService {

    private final FireStationRepository fireStationRepository;
    private final PersonService personService;

    @Autowired
    public FireStationService(FireStationRepository fireStationRepository, PersonService personService) {
        this.personService = personService;
        this.fireStationRepository = fireStationRepository;
    }

    public FireStationResponseDTO getPeopleByFireStationWithAdultAndChildCount(int stationNumber) {
        var persons = fireStationRepository.getPersonsWithFireStations(stationNumber);
        var countChild = 0;
        var countAdult = 0;

        for (Person person : persons) {

            int age = personService.getAge(person.getFirstName(), person.getLastName()); //Utilise getAge pour récupérer l'age des person
            if (age > 18) { //Si +18 ans alors adulte, sinon enfant
                countAdult++;
            }
            else {
                countChild++;
            }
        }

        return new FireStationResponseDTO(persons, countAdult, countChild);
    }

    public int getFireStationByAddress(String address) {
        for (FireStation fireStation : FIRE_STATIONS) {
            if (fireStation.getAddress().equals(address)) {
                return fireStation.getStation();
            }
        }
        return -1;
    }
}
