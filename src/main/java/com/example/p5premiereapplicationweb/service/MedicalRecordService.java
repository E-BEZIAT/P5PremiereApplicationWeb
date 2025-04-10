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

    /**
     * Save a new MedicalRecord in the list
     * @param medicalRecordParameter
     */
    public void addMedicalRecord(MedicalRecordParameter medicalRecordParameter) {
        MedicalRecord medicalRecord = new MedicalRecord(
                medicalRecordParameter.getFirstName(),
                medicalRecordParameter.getLastName(),
                medicalRecordParameter.getBirthdate(),
                medicalRecordParameter.getMedications(),
                medicalRecordParameter.getAllergies()
        );
        medicalRecordRepository.saveMedicalRecord( medicalRecord );
    }

    /**
     * Delete a MedicalRecord from a list
     * @param firstName
     * @param lastName
     */
    public void deleteMedicalRecord(String firstName, String lastName) {
        medicalRecordRepository.deleteMedicalRecord(firstName, lastName);
    }

    /**
     * Update a MedicalRecord from a list
     * @param medicalRecordParameter
     */
    public void updateMedicalRecord(MedicalRecordParameter medicalRecordParameter) {
        MedicalRecord medicalRecord = medicalRecordRepository.getMedicalRecordWithFirstNameAndLastName(
                medicalRecordParameter.getFirstName(),
                medicalRecordParameter.getLastName()
        );
        medicalRecord.setBirthdate(medicalRecordParameter.getBirthdate());
        medicalRecord.setMedications(medicalRecordParameter.getMedications());
        medicalRecord.setAllergies(medicalRecordParameter.getAllergies());
    }
}
