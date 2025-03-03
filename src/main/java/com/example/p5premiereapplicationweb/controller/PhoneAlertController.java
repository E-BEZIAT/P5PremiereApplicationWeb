package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.response.PhoneAlertResponseDTO;
import com.example.p5premiereapplicationweb.service.FireStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/phoneAlert")
public class PhoneAlertController {

    private final FireStationService fireStationService;

    @Lazy
    @Autowired
    public PhoneAlertController(FireStationService fireStationService) {
        this.fireStationService = fireStationService;
    }

    @GetMapping
    public PhoneAlertResponseDTO getPhoneNumberByFireStation(@RequestParam int fireStation) {
        return fireStationService.getListOfPhoneNumbers(fireStation);
    }

}

