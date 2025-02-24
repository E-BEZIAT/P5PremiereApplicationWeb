package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.JsonReader;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.service.SafetyNetService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/data")
public class DataController {

    @GetMapping("/init")
    public SafetyNetData getData() {
        JsonReader jsonReader = new JsonReader();
        SafetyNetData data;
        try {
            data = jsonReader.read();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        SafetyNetService.PERSONS = data.getPersons();
        SafetyNetService.FIRE_STATIONS = data.getFireStations();
        SafetyNetService.MEDICAL_RECORDS = data.getMedicalRecords();
        return data;
    }
}
