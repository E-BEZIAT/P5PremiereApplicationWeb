package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.parameter.FireStationParameter;
import com.example.p5premiereapplicationweb.model.response.FireStationResponseDTO;
import com.example.p5premiereapplicationweb.model.response.PhoneAlertResponseDTO;
import com.example.p5premiereapplicationweb.model.response.StationResponseDTO;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/phoneAlert")
    public PhoneAlertResponseDTO getPhoneNumberByFireStation(@RequestParam int fireStation) {
        return fireStationService.getListOfPhoneNumbers(fireStation);
    }

    @GetMapping("/flood/stations")
    public List<StationResponseDTO> getHousesByStation(@RequestParam List<Integer> stations) {
        return fireStationService.listOfHouseServedByStation(stations);
    }

    @PostMapping("/firestation")
    public ResponseEntity<String> addFireStation(@RequestBody FireStationParameter fireStationParameter) {
        fireStationService.addFireStation(fireStationParameter);
        return ResponseEntity.status(HttpStatus.CREATED).body("FireStation ajoutée avec succès");
    }

    @DeleteMapping("/firestation")
    public void deleteFireStation(@RequestParam String address, @RequestParam int StationNumber) {
        fireStationService.deleteFireStation(address, StationNumber);
    }

    @PatchMapping("/firestation")
    public void updateFireStation(@RequestBody FireStationParameter fireStationParameter) {
        fireStationService.updateFireStation(fireStationParameter);
    }
}

