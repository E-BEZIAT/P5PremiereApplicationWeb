package com.example.p5premiereapplicationweb.serviceTest;

import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.model.parameter.MedicalRecordParameter;
import com.example.p5premiereapplicationweb.repository.MedicalRecordRepository;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MedicalRecordServiceTest {

    @Mock
    private MedicalRecordRepository medicalRecordRepository;

    @Mock
    private MedicalRecordService medicalRecordService;

    @Mock
    private SafetyNetData safetyNetData;

    @BeforeEach
    public void setUp() {
        medicalRecordService = new MedicalRecordService(safetyNetData, medicalRecordRepository);
    }
    @Test
    public void testAddMedicalRecord() {
        MedicalRecordParameter parameter = new MedicalRecordParameter();
        parameter.setFirstName("John");
        parameter.setLastName("Doe");
        parameter.setBirthdate("08/05/1996");
        parameter.setMedications(List.of("tradoxidine:400mg"));
        parameter.setAllergies(List.of("illisoxian"));

        ArgumentCaptor<MedicalRecord> captor = ArgumentCaptor.forClass(MedicalRecord.class);

        doNothing().when(medicalRecordRepository).saveMedicalRecord(any(MedicalRecord.class));
        medicalRecordService.addMedicalRecord(parameter);

        verify(medicalRecordRepository).saveMedicalRecord(captor.capture());
        MedicalRecord medicalRecord = captor.getValue();
        assertEquals("John", medicalRecord.getFirstName());
        assertEquals("Doe", medicalRecord.getLastName());
        assertEquals("08/05/1996", medicalRecord.getBirthdate());
        assertEquals(List.of("tradoxidine:400mg"), medicalRecord.getMedications());
        assertEquals(List.of("illisoxian"), medicalRecord.getAllergies());
    }

    @Test
    public void testDeleteMedicalRecord() {
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setFirstName("John");
        medicalRecord.setLastName("Doe");
        medicalRecord.setBirthdate("08/05/1996");
        medicalRecord.setMedications(List.of("tradoxidine:400mg"));
        medicalRecord.setAllergies(List.of("illisoxian"));

        doNothing().when(medicalRecordRepository).deleteMedicalRecord(anyString(), anyString());

        medicalRecordService.deleteMedicalRecord(medicalRecord.getFirstName(), medicalRecord.getLastName());

        verify(medicalRecordRepository, times(1)).deleteMedicalRecord(anyString(), anyString());
    }

    @Test
    public void testUpdateMedicalRecord() {
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setFirstName("John");
        medicalRecord.setLastName("Doe");
        medicalRecord.setBirthdate("08/05/1996");
        medicalRecord.setMedications(List.of("tradoxidine:400mg"));
        medicalRecord.setAllergies(List.of("illisoxian"));

        MedicalRecordParameter parameter = new MedicalRecordParameter();
        parameter.setFirstName("John");
        parameter.setLastName("Doe");
        parameter.setBirthdate("08/05/1996");
        parameter.setMedications(List.of("tradoxidine:400mg"));
        parameter.setAllergies(List.of("illisoxian"));

        when(medicalRecordRepository.getMedicalRecordWithFirstNameAndLastName("John", "Doe")).thenReturn(medicalRecord);

        medicalRecordService.updateMedicalRecord(parameter);

        verify(medicalRecordRepository, times(1)).getMedicalRecordWithFirstNameAndLastName("John", "Doe");
    }
}
