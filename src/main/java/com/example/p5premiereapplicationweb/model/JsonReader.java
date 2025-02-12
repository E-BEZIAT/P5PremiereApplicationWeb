package com.example.p5premiereapplicationweb.model;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.awt.print.Book;
import java.io.File;
import java.io.IOException;

public class JsonReader {

    public static void main(String[] args) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        File JsonFile = new File("src/main/resources/data.json");
        JSON json = objectMapper.readValue(JsonFile, JSON.class);

        System.out.println(json);
    }
}
