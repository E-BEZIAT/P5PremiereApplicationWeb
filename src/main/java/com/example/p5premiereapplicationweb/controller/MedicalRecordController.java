package com.example.p5premiereapplicationweb.controller;

import com.example.p5premiereapplicationweb.model.parameter.MedicalRecordParameter;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import org.springframework.web.bind.annotation.*;

@RestController
public class MedicalRecordController {
    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    @PostMapping("/medicalRecord")
    public void addMedicalRecord(@RequestBody MedicalRecordParameter medicalRecord) {
        medicalRecordService.addMedicalRecord(medicalRecord);
    }

    @DeleteMapping("/medicalRecord")
    public void deleteMedicalRecord(@RequestBody MedicalRecordParameter medicalRecord) {
        medicalRecordService.deleteMedicalRecord(medicalRecord);
    }

    @PutMapping("/medicalRecord")
    public void updateMedicalRecord(@RequestBody MedicalRecordParameter medicalRecord) {
        medicalRecordService.updateMedicalRecord(medicalRecord);
    }
}
