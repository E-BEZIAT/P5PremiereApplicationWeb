package com.example.p5premiereapplicationweb.repositoryTest;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.repository.MedicalRecordRepository;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class MedicalRecordRepositoryTest {

    private List<MedicalRecord> originalMedicalRecords;

    private MedicalRecordRepository medicalRecordRepository;

    @BeforeEach
    public void setUp() throws Exception {

        medicalRecordRepository = new MedicalRecordRepository();

        FireStation fireStation1 = new FireStation("Av de France", 10);
        FireStation fireStation2 = new FireStation("Av de La Paix", 20);

        FireStationService.FIRE_STATIONS = new ArrayList<>(List.of(fireStation1, fireStation2));

        Person person1 = new Person(
                "John",
                "Doe",
                "Av de France",
                "Paris",
                "1234567890",
                "johnDoe@gmail.com"
        );
        Person person2 = new Person(
                "Jane",
                "Doe",
                "Av de La Paix",
                "Paris",
                "0987654321",
                "janeDoe@gmail.com"
        );

        PersonService.PERSONS = List.of(person1, person2);

        MedicalRecord medicalRecord1 = new MedicalRecord(
                "John",
                "Doe",
                "08/05/1985",
                List.of("Doliprane"),
                List.of()
        );
        MedicalRecord medicalRecord2 = new MedicalRecord(
                "Jane",
                "Doe",
                "12/02/1986",
                List.of(),
                List.of("Peanut", "Banana")
        );

        MedicalRecordService.MEDICAL_RECORDS = new ArrayList<>(List.of(medicalRecord1, medicalRecord2));

        originalMedicalRecords = new ArrayList<>(MedicalRecordService.MEDICAL_RECORDS);
    }

    @AfterEach
    public void tearDown() throws Exception {

        MedicalRecordService.MEDICAL_RECORDS = new ArrayList<>(originalMedicalRecords);
    }

    @Test
    public void testGetMedicalRecordByName() {

        Optional<MedicalRecord> result = medicalRecordRepository.getMedicalRecordByName("Jane", "Doe");

        assertNotNull(result);
        assertTrue(result.isPresent());
        assertEquals("Jane", result.get().getFirstName());
        assertEquals("Doe", result.get().getLastName());
        assertEquals("12/02/1986", result.get().getBirthdate());
    }

    @Test
    public void testGetMedicalRecordWithFirstNameAndLastName() {

        MedicalRecord result = medicalRecordRepository.getMedicalRecordWithFirstNameAndLastName("John", "Doe");

        assertNotNull(result);
        assertEquals("John", result.getFirstName());
        assertEquals("Doe", result.getLastName());
        assertEquals("08/05/1985", result.getBirthdate());
    }

    @Test
    public void testSaveMedicalRecord() {

        MedicalRecord medicalRecord = new MedicalRecord(
                "Franklin",
                "Doe",
                "06/01/2015",
                List.of(),
                List.of("cramberry")
        );
        medicalRecordRepository.saveMedicalRecord(medicalRecord);

        assertEquals(3, MedicalRecordService.MEDICAL_RECORDS.size());
        assertEquals("Franklin", MedicalRecordService.MEDICAL_RECORDS.get(2).getFirstName());
        assertEquals("06/01/2015", MedicalRecordService.MEDICAL_RECORDS.get(2).getBirthdate());
    }

    @Test
    public void testDeleteMedicalRecord() {

        medicalRecordRepository.deleteMedicalRecord("John", "Doe");

        assertEquals(1, MedicalRecordService.MEDICAL_RECORDS.size());
        assertNotEquals("John", MedicalRecordService.MEDICAL_RECORDS.getFirst().getFirstName());
    }
}
