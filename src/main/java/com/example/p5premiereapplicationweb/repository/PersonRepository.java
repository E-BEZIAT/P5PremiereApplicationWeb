package com.example.p5premiereapplicationweb.repository;

import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.example.p5premiereapplicationweb.service.SafetyNetService.PERSONS;

@Service
public class PersonRepository {

    private final MedicalRecordService medicalRecordService;

    @Autowired
    public PersonRepository(MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }
    public List<Person> getPersonsWithAddress(String address) {
        return PERSONS.stream()
                .filter(pAddress -> pAddress.getAddress().equals(address))
                .toList();
    }

    public List<Person> getPersonsWithLastName(String lastName) {
        return PERSONS.stream()
                .filter(pLastName -> pLastName.getLastName().equals(lastName))
                .toList();
    }

    public List<String> getEmailsFromCity(String city) {
        return PERSONS.stream()
                .filter(pCity -> pCity.getCity().equals(city))
                .map(Person::getEmail)
                .toList();
    }
}
