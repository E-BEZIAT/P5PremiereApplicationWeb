package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class SafetyNetService {

    private final List<Person> persons;
    private final List<FireStation> fireStations;
    private final List<MedicalRecord> medicalRecords;

    public SafetyNetService(List<Person> persons, List<FireStation> fireStations, List<MedicalRecord> medicalRecords) {
        this.persons = persons;
        this.fireStations = fireStations;
        this.medicalRecords = medicalRecords;

    }

    public List<Person> getPersonsWithFireStations(int stationNumber) {
        List<String> addresses = fireStations.stream()
                .filter(fs -> fs.getStation() == stationNumber)
                .map(FireStation::getAddress)
                .toList();

        return persons.stream()
                .filter(p -> addresses.contains(p.getAddress()))
                .collect(Collectors.toList());

    }


}
