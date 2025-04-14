package com.example.p5premiereapplicationweb.repository;

import com.example.p5premiereapplicationweb.model.MedicalRecord;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.example.p5premiereapplicationweb.service.MedicalRecordService.MEDICAL_RECORDS;

@Service
public class MedicalRecordRepository {

    public Optional<MedicalRecord> getMedicalRecordByName(String firstName, String lastName) {
        return MEDICAL_RECORDS.stream()
                .filter(person -> person.getFirstName().equals(firstName) && person.getLastName().equals(lastName))
                .findFirst();
    }

    /**
     * Add a Medicalrecord to a list
     * @param medicalRecord
     */
    public void saveMedicalRecord(MedicalRecord medicalRecord) {
        MEDICAL_RECORDS.add(medicalRecord);
    }

    /**
     * Delete a Medicalrecord from a list
     * @param firstName
     * @param lastName
     */
    public void deleteMedicalRecord(String firstName, String lastName) {
        MEDICAL_RECORDS.removeIf(mr -> mr.getFirstName().equals(firstName) && mr.getLastName().equals(lastName));
    }

    /**
     * Get a Medicalrecord from the firstname and lastname of a person
     * @param firstName
     * @param lastName
     * @return
     */
    public MedicalRecord getMedicalRecordWithFirstNameAndLastName(String firstName, String lastName) {
        return MEDICAL_RECORDS.stream()
                .filter(mr -> mr.getFirstName().equals(firstName) && mr.getLastName().equals(lastName))
                .findFirst().orElseThrow();
    }
}
