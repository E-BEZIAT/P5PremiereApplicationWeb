package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.response.StationsResponseDTO;
import com.example.p5premiereapplicationweb.service.FireStationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/flood")
public class StationsController {

    private final FireStationService fireStationService;

    public StationsController(FireStationService fireStationService) {
        this.fireStationService = fireStationService;
    }

   @GetMapping("/stations")
    public List<StationsResponseDTO> getHousesByStation(@RequestParam List<Integer> stations) {
        return fireStationService.listOfHouseServedByStation(stations);
   }
}
