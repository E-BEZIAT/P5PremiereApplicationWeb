package com.example.p5premiereapplicationweb.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.IOException;
@Slf4j
public class JsonReader {

    public SafetyNetData read() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        File dataJsonFile = new File("src/main/resources/data.json");
        SafetyNetData data = objectMapper.readValue(dataJsonFile, SafetyNetData.class);

        System.out.println(data);
        //log.info("data {}", data);
        return data;
    }
}
