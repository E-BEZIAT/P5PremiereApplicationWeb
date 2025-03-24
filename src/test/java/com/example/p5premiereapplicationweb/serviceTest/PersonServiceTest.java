package com.example.p5premiereapplicationweb.serviceTest;

import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.model.parameter.PersonParameter;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import com.example.p5premiereapplicationweb.repository.PersonRepository;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

public class PersonServiceTest {

    @Mock
    private PersonRepository personRepository;

    @Mock
    private PersonService personService;

    @Mock
    private MedicalRecordService medicalRecordService;

    @Mock
    private SafetyNetData safetyNetData;

    @Mock
    private FireStationRepository fireStationRepository;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        personService = new PersonService(safetyNetData, medicalRecordService, personRepository, fireStationRepository);
    }

    @Test
    public void addPersonTest() {
        PersonParameter personParameter = new PersonParameter();
        personParameter.setFirstName("John");
        personParameter.setLastName("Doe");
        personParameter.setEmail("john@doe.com");
        personParameter.setAddress("123 Fire St");
        personParameter.setCity("New York");
        personParameter.setPhone("1234567890");
        personParameter.setZip(97451);
        ArgumentCaptor<Person> captor = ArgumentCaptor.forClass(Person.class);

        doNothing().when(personRepository).savePerson(any(Person.class));
        personService.addPerson(personParameter);

        verify(personRepository).savePerson(captor.capture());
        Person person = captor.getValue();
        assertEquals("John", person.getFirstName());
        assertEquals("Doe", person.getLastName());
        assertEquals("john@doe.com", person.getEmail());
        assertEquals("123 Fire St", person.getAddress());
        assertEquals("1234567890", person.getPhone());
        assertEquals("New York", person.getCity());
        assertEquals(97451, person.getZip());
    }

    @Test
    public void testDeletePerson() {
        Person person = new Person();
        person.setFirstName("John");
        person.setLastName("Doe");
        person.setEmail("john@doe.com");
        person.setAddress("123 Fire St");
        person.setCity("New York");
        person.setPhone("1234567890");
        person.setZip(97451);

        doNothing().when(personRepository).deletePerson(anyString(), anyString());
        personService.deletePerson(person.getFirstName(), person.getLastName());

        verify(personRepository, times(1)).deletePerson(person.getFirstName(), person.getLastName());
    }

    @Test
    public void testUpdatePerson() {
        Person person = new Person();
        person.setFirstName("John");
        person.setLastName("Doe");
        person.setEmail("john@doe.com");
        person.setAddress("123 Fire St");
        person.setCity("New York");
        person.setPhone("1234567890");
        person.setZip(97451);

        PersonParameter personParameter = new PersonParameter();
        personParameter.setFirstName("John");
        personParameter.setLastName("Doe");
        personParameter.setEmail("john@doe.com");
        personParameter.setAddress("123 Fire St");
        personParameter.setCity("New York");
        personParameter.setPhone("1234567890");
        personParameter.setZip(97451);

        when(personRepository.getPersonsWithFirstNameAndLastName("John", "Doe")).thenReturn(person);

        personService.updatePerson(personParameter);

        verify(personRepository, times(1)).getPersonsWithFirstNameAndLastName("John", "Doe");
    }
}
