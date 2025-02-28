package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.service.SafetyNetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Stations")
public class StationsController {

    private final SafetyNetService safetyNetService;

    public StationsController(SafetyNetService safetyNetService) {
        this.safetyNetService = safetyNetService;
    }

   /** @GetMapping
    /**public Map<String, Object> getHousesByStation(@RequestParam int stationNumber) {
        List<String> personsAddress = safetyNetService.getAddressByFireStation(stationNumber);
        List<List<Person>> persons = personsAddress.stream()
                .map(safetyNetService::getPersonsWithAddress)
                .toList();

    }**/
}
