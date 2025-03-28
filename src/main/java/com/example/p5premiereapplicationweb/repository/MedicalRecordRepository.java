package com.example.p5premiereapplicationweb.repository;

import com.example.p5premiereapplicationweb.model.MedicalRecord;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.example.p5premiereapplicationweb.service.PersonService.MEDICAL_RECORDS;

@Service
public class MedicalRecordRepository {


    public Optional<MedicalRecord> getMedicalRecordByName(String firstName, String lastName) {
        return MEDICAL_RECORDS.stream()
                .filter(person -> person.getFirstName().equals(firstName) && person.getLastName().equals(lastName))
                .findFirst();
    }

    public void saveMedicalRecord(MedicalRecord medicalRecord) {
        MEDICAL_RECORDS.add(medicalRecord);
    }

    public void deleteMedicalRecord(String firstName, String lastName) {
        MEDICAL_RECORDS.removeIf(mr -> mr.getFirstName().equals(firstName) && mr.getLastName().equals(lastName));
    }

    public MedicalRecord getMedicalRecordWithFirstNameAndLastName(String firstName, String lastName) {
        return MEDICAL_RECORDS.stream()
                .filter(mr -> mr.getFirstName().equals(firstName) && mr.getLastName().equals(lastName))
                .findFirst().orElseThrow();
    }
}
