package com.example.p5premiereapplicationweb.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
@Service
public class JsonReader {

    public SafetyNetData read() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        File dataJsonFile = new File("src/main/resources/data.json");
        SafetyNetData data = objectMapper.readValue(dataJsonFile, SafetyNetData.class);
        System.out.println(data);
        return data;
    }
}
