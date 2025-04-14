package com.example.p5premiereapplicationweb.service;

import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.model.parameter.MedicalRecordParameter;
import com.example.p5premiereapplicationweb.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalRecordService {

    public static List<MedicalRecord> MEDICAL_RECORDS;
    private final MedicalRecordRepository medicalRecordRepository;
    private final DataService dataService;

    @Autowired
    public MedicalRecordService(SafetyNetData safetyNetData, MedicalRecordRepository medicalRecordRepository, DataService dataService) {
        if (MEDICAL_RECORDS == null) {
            MEDICAL_RECORDS = safetyNetData.getMedicalRecords();
        }
        this.medicalRecordRepository = medicalRecordRepository;
        this.dataService = dataService;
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

        dataService.writeData();
    }

    /**
     * Delete a MedicalRecord from a list
     * @param firstName
     * @param lastName
     */
    public void deleteMedicalRecord(String firstName, String lastName) {
        medicalRecordRepository.deleteMedicalRecord(firstName, lastName);

        dataService.writeData();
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

        dataService.writeData();
    }
}
