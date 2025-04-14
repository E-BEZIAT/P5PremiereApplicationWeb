package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.JsonReader;
import com.example.p5premiereapplicationweb.model.JsonWriter;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class DataService {
    public void initData() {
        JsonReader jsonReader = new JsonReader();
        SafetyNetData data;
        try {
            data = jsonReader.read();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        PersonService.PERSONS = data.getPersons();
        FireStationService.FIRE_STATIONS = data.getFireStations();
        MedicalRecordService.MEDICAL_RECORDS = data.getMedicalRecords();
    }

    public void writeData() {
        SafetyNetData data = new SafetyNetData();
        data.setPersons(PersonService.PERSONS);
        data.setFireStations(FireStationService.FIRE_STATIONS);
        data.setMedicalRecords(MedicalRecordService.MEDICAL_RECORDS);

        JsonWriter jsonWriter = new JsonWriter();
        try {
            jsonWriter.write(data);
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de l'écriture dans le fichier", e);
        }
    }
}
