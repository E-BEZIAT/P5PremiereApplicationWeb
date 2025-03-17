package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.model.parameter.MedicalRecordParameter;
import com.example.p5premiereapplicationweb.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalRecordService {

    public static List<Person> PERSONS;
    public static List<FireStation> FIRE_STATIONS;
    public static List<MedicalRecord> MEDICAL_RECORDS;
    private final MedicalRecordRepository medicalRecordRepository;

    @Autowired
    public MedicalRecordService(SafetyNetData safetyNetData, MedicalRecordRepository medicalRecordRepository) {
        if (PERSONS == null || FIRE_STATIONS == null || MEDICAL_RECORDS == null) {
            PERSONS = safetyNetData.getPersons();
            FIRE_STATIONS = safetyNetData.getFireStations();
            MEDICAL_RECORDS = safetyNetData.getMedicalRecords();
        }
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public Optional<MedicalRecord> getMedicalRecordByName(String firstName, String lastName) {
        return MEDICAL_RECORDS.stream()
                .filter(person -> person.getFirstName().equals(firstName) && person.getLastName().equals(lastName))
                .findFirst();
    }

    public void addMedicalRecord(MedicalRecordParameter medicalRecordParameter) {
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setFirstName(medicalRecordParameter.getFirstName());
        medicalRecord.setLastName(medicalRecordParameter.getLastName());
        medicalRecord.setBirthdate(medicalRecordParameter.getBirthdate());
        medicalRecord.setMedications(medicalRecordParameter.getMedications());
        medicalRecord.setAllergies(medicalRecordParameter.getAllergies());

        medicalRecordRepository.saveMedicalRecord( medicalRecord );
    }

    public void deleteMedicalRecord(String firstName, String lastName) {
        medicalRecordRepository.deleteMedicalRecord(firstName, lastName);
    }

    public void updateMedicalRecord(MedicalRecordParameter medicalRecordParameter) {
        MedicalRecord medicalRecord = medicalRecordRepository.getMedicalRecordWithFirstNameAndLastName(
                medicalRecordParameter.getFirstName(),
                medicalRecordParameter.getLastName()
        ).orElseThrow();

            medicalRecord.setBirthdate(medicalRecordParameter.getBirthdate());
            medicalRecord.setMedications(medicalRecordParameter.getMedications());
            medicalRecord.setAllergies(medicalRecordParameter.getAllergies());

    }
}
