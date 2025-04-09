/**package com.example.p5premiereapplicationweb.test;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class FireStationTest {

    //@Autowired
    //private MockMvc mockMvc;

    private FireStationRepository firestationRepository;

    @BeforeEach
    public void setUp1() throws Exception {
        firestationRepository = new FireStationRepository();

        FireStation fireStation1 = new FireStation("Av de France", 10);
        FireStation fireStation2 = new FireStation("Av de La Paix", 20);

        PersonService.FIRE_STATIONS = List.of(fireStation1, fireStation2);

        Person person1 = new Person("John", "Doe", "Av de France", "Paris", "1234567890", "johnDoe@gmail.com");
        Person person2 = new Person("Jane", "Doe", "Av de La Paix", "Paris", "0987654321", "janeDoe@gmail.com");

        PersonService.PERSONS = List.of(person1, person2);

        MedicalRecord medicalRecord1 = new MedicalRecord("John", "Doe", "08/05/1985", List.of("Doliprane"), List.of());
        MedicalRecord medicalRecord2 = new MedicalRecord("Jane", "Doe", "08/05/1985", List.of(), List.of("Peanut", "Banana"));

        PersonService.MEDICAL_RECORDS = List.of(medicalRecord1, medicalRecord2);
    }

    public void setUp() throws Exception {
        mockMvc.perform(get("/init"))
               .andExpect(status().isOk());
    }

    @Test
    public void testGetPersonsWithFireStations() {
        List<Person> result = firestationRepository.getPersonsWithFireStations(10);

        assertNotNull(result);
        assertEquals(1, result.size());

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
    }

}**/
