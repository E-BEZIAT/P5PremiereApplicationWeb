package com.example.p5premiereapplicationweb;

import com.example.p5premiereapplicationweb.model.JsonReader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class P5PremiereApplicationWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(P5PremiereApplicationWebApplication.class, args);
        JsonReader jsonReader = new JsonReader();
        try {
            jsonReader.read();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
