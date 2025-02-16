package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.JsonReader;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping
public class DataController {
    @GetMapping(produces = "application/json")
    public SafetyNetData getData() {
        JsonReader jsonReader = new JsonReader();
        SafetyNetData data = null;
        try {
            data = jsonReader.read();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return data;
    }

}
