package com.example.p5premiereapplicationweb.Configuration;

import com.example.p5premiereapplicationweb.model.JsonReader;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
@Configuration
public class SafetyNetConfig {

    @Bean
    public SafetyNetData safetyNetData(JsonReader jsonReader) throws IOException {
        return jsonReader.read();
    }
}
