package com.example.p5premiereapplicationweb.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class JsonWriter {

    public SafetyNetData write(SafetyNetData data) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        File dataJsonFile = new File("src/main/resources/data.json");

        objectMapper.writerWithDefaultPrettyPrinter().writeValue(dataJsonFile, data);
        return data;
    }
}
