package com.example.p5premiereapplicationweb.repositoryTest;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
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

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class FireStationRepositoryTest {

    private List<FireStation> originalFireStations;

    private FireStationRepository firestationRepository;

    @BeforeEach
    public void setUp() throws Exception {

        firestationRepository = new FireStationRepository();

        FireStation fireStation1 = new FireStation("Av de France", 10);
        FireStation fireStation2 = new FireStation("Av de La Paix", 20);

        FireStationService.FIRE_STATIONS = new ArrayList<>(List.of(fireStation1, fireStation2));

        originalFireStations = new ArrayList<>(FireStationService.FIRE_STATIONS);

        Person person1 = new Person(
                "John",
                "Doe",
                "Av de France",
                "Paris",
                "1234567890",
                "johnDoe@gmail.com"
        );
        Person person2 = new Person("Jane",
                "Doe", "Av de La Paix",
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
                "08/05/1985",
                List.of(),
                List.of("Peanut", "Banana")
        );

        MedicalRecordService.MEDICAL_RECORDS = List.of(medicalRecord1, medicalRecord2);
    }

    @AfterEach
    public void tearDown() throws Exception {

        FireStationService.FIRE_STATIONS = new ArrayList<>(originalFireStations);
    }

    @Test
    public void testGetPersonsWithFireStations() {

        List<Person> result = firestationRepository.getPersonsWithFireStations(10);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("John", result.getFirst().getFirstName());
    }

    @Test
    public void testGetPhoneNumberWithFireStations() {

        List<String> result = firestationRepository.getPhoneNumberWithFireStations(10);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("1234567890", result.getFirst());
    }

    @Test
    public void testGetFireStationByAddress() {

        int result = firestationRepository.getFireStationByAddress("Av de France");

        assertEquals(10, result);
    }

    @Test
    public void testGetAddressByFireStation() {

        List<String> result = firestationRepository.getAddressByFireStation(List.of(10));

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Av de France", result.getFirst());
    }

    @Test
    public void testGetFireWithAddress() {

        FireStation result = firestationRepository.getFireWithAddress("Av de France");

        assertNotNull(result);
        assertEquals(10, result.getStation());
    }

    @Test
    public void testSaveFireStation() {

        FireStation fireStation = new FireStation("Av Jean Moulin", 15);
        firestationRepository.saveFireStation(fireStation);

        assertEquals(3, FireStationService.FIRE_STATIONS.size());
        assertEquals(15, FireStationService.FIRE_STATIONS.get(2).getStation());
        assertEquals("Av Jean Moulin", FireStationService.FIRE_STATIONS.get(2).getAddress());
    }

    @Test
    public void testDeleteFireStation() {

        firestationRepository.deleteFireStation("Av de La Paix", 20);

        assertEquals(1, FireStationService.FIRE_STATIONS.size());
        assertNotEquals("Av de La Paix", FireStationService.FIRE_STATIONS.getFirst().getAddress());
    }
}
