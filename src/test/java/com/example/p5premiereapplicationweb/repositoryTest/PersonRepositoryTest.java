package com.example.p5premiereapplicationweb.repositoryTest;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.repository.PersonRepository;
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
public class PersonRepositoryTest {

    private List<Person> originalPersons;

    private PersonRepository personRepository;

    @BeforeEach
    public void setUp() throws Exception {
        personRepository = new PersonRepository();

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

        PersonService.PERSONS = new ArrayList<>(List.of(person1, person2));

        originalPersons = new ArrayList<>(PersonService.PERSONS);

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

        PersonService.PERSONS = new ArrayList<>(originalPersons);
    }

    @Test
    public void testGetPersonsWithAddress() {

        List<Person> result = personRepository.getPersonsWithAddress("Av de France");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("John", result.getFirst().getFirstName());
        assertEquals("Doe", result.getFirst().getLastName());
    }

    @Test
    public void testGetPersonsWithLastName() {

        List<Person> result = personRepository.getPersonsWithLastName("Doe");

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("John", result.get(0).getFirstName());
        assertEquals("Doe", result.get(0).getLastName());
        assertEquals("Jane", result.get(1).getFirstName());
        assertEquals("Doe", result.get(1).getLastName());
    }

    @Test
    public void testGetPersonsWithFirstNameAndLastName() {

        Person result = personRepository.getPersonsWithFirstNameAndLastName("Jane", "Doe");

        assertNotNull(result);
        assertEquals("Jane", result.getFirstName());
        assertEquals("Doe", result.getLastName());
        assertEquals("Av de La Paix", result.getAddress());
    }

    @Test
    public void testGetEmailsFromCity() {

        List<String> result = personRepository.getEmailsFromCity("Paris");

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("johnDoe@gmail.com", result.get(0));
        assertEquals("janeDoe@gmail.com", result.get(1));
    }

    @Test
    public void testSavePerson() {

        Person person = new Person(
                "Franklin",
                "Doe",
                "Av Jean Moulin",
                "Paris",
                "1234509876",
                "franklinDoe@gmail.com"
        );
        personRepository.savePerson(person);

        assertNotNull(PersonService.PERSONS);
        assertEquals(3, PersonService.PERSONS.size());
        assertEquals("Franklin", PersonService.PERSONS.get(2).getFirstName());
        assertEquals("Doe", PersonService.PERSONS.get(2).getLastName());
        assertEquals("Av Jean Moulin", PersonService.PERSONS.get(2).getAddress());
    }

    @Test
    public void testDeletePerson() {

        personRepository.deletePerson("Jane", "Doe");

        assertNotNull(PersonService.PERSONS);
        assertEquals(1, PersonService.PERSONS.size());
        assertNotEquals("Jane", PersonService.PERSONS.getFirst().getFirstName());
    }
}
