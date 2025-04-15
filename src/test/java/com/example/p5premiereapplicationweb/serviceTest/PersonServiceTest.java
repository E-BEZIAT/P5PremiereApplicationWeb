package com.example.p5premiereapplicationweb.serviceTest;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.model.parameter.PersonParameter;
import com.example.p5premiereapplicationweb.model.response.*;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import com.example.p5premiereapplicationweb.repository.MedicalRecordRepository;
import com.example.p5premiereapplicationweb.repository.PersonRepository;
import com.example.p5premiereapplicationweb.service.DataService;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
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

    @Mock
    private MedicalRecordRepository medicalRecordRepository;

    @Mock
    private DataService dataService;

    @BeforeEach
    public void setUp() {

        MockitoAnnotations.openMocks(this);
        personService = new PersonService(
                safetyNetData,
                personRepository,
                fireStationRepository,
                medicalRecordRepository,
                dataService
        );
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

        doNothing().when(personRepository).savePerson(any(Person.class));
        personService.addPerson(personParameter);

        verify(personRepository).savePerson(new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                97451,
                "1234567890",
                "john@doe.com"
        ));
        verify(dataService, times(1)).writeData();
    }

    @Test
    public void testDeletePerson() {

        Person person = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                "1234567890",
                "john@doe.com"
        );

        doNothing().when(personRepository).deletePerson(anyString(), anyString());
        personService.deletePerson(person.getFirstName(), person.getLastName());

        verify(personRepository, times(1))
                .deletePerson(person.getFirstName(), person.getLastName());
        verify(dataService, times(1)).writeData();
    }

    @Test
    public void testUpdatePerson() {

        Person person = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                "1234567890",
                "john@doe.com"
        );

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
        verify(dataService, times(1)).writeData();
    }

    @Test
    public void testGetAge() {

        MedicalRecord medicalRecord = new MedicalRecord(
                "John",
                "Doe",
                "05/08/1995",
                List.of(),
                List.of()
        );

        when(medicalRecordRepository.getMedicalRecordByName("John", "Doe")).thenReturn(Optional.of(medicalRecord));

        int expectedAge = Period.between(LocalDate.of(1995, 5, 8), LocalDate.now()).getYears();
        int actualAge = personService.getAge("John", "Doe");

        assertEquals(expectedAge, actualAge);
        verify(medicalRecordRepository, times(1)).getMedicalRecordByName("John", "Doe");

        assertEquals(List.of(), medicalRecord.getMedications());
        assertEquals(List.of(), medicalRecord.getAllergies());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate birthdate = LocalDate.parse(medicalRecord.getBirthdate(), formatter);
        assertEquals(LocalDate.of(1995, 5, 8), birthdate);
    }

    @Test
    public void testGetAgeWhenMedicalRecordIsNull() {

        when(medicalRecordRepository.getMedicalRecordByName(null, null)).thenReturn(Optional.empty());

        int actualAge = personService.getAge(null, null);

        assertEquals(0, actualAge);
    }

    @Test
    public void testGetPersonsAndInformationsForAddress() {

        Person person = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                "1234567890",
                "john@doe.com"
        );

        MedicalRecord medicalRecord = new MedicalRecord(
                "John",
                "Doe",
                "05/08/1985",
                List.of(),
                List.of()
        );

        when(personRepository.getPersonsWithAddress("123 Fire St")).thenReturn(List.of(person));
        when(medicalRecordRepository.getMedicalRecordByName("John", "Doe")).thenReturn(Optional.of(medicalRecord));
        when(fireStationRepository.getFireStationByAddress("123 Fire St")).thenReturn(1);

        List<FireResponseDTO> result = personService.getPersonsAndInformationsForAddress("123 Fire St");

        verify(fireStationRepository, times(1)).getFireStationByAddress("123 Fire St");
        assertEquals("John", result.getFirst().getFirstName());
        assertEquals("Doe", result.getFirst().getLastName());
        assertEquals("1234567890", result.getFirst().getPhone());
        assertEquals(39, result.getFirst().getAge());
        assertEquals(1, result.getFirst().getFireStationNumber());
        assertEquals(medicalRecord, result.getFirst().getMedicalRecord());
    }

    @Test
    public void testGetPeopleByFireStationWithAdultAndChildCount() {

        Person person1 = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                "1234567890",
                "john@doe.com"
        );

        Person person2 = new Person(
                "Franklin",
                "Doe",
                "123 Fire St",
                "New York",
                "0987654321",
                "franklin@doe.com"
        );

        MedicalRecord medicalRecord1 = new MedicalRecord(
                "John",
                "Doe",
                "05/08/1985",
                List.of(),
                List.of()
        );

        MedicalRecord medicalRecord2 = new MedicalRecord(
                "Franklin",
                "Doe",
                "07/10/2015",
                List.of(),
                List.of()
        );

        when(medicalRecordRepository.getMedicalRecordByName("John", "Doe")).thenReturn(Optional.of(medicalRecord1));
        when(medicalRecordRepository.getMedicalRecordByName("Franklin", "Doe")).thenReturn(Optional.of(medicalRecord2));
        when(fireStationRepository.getPersonsWithFireStations(1)).thenReturn(List.of(person1, person2));

        int countChild = 1;
        int countAdult = 1;

        FireStationResponseDTO result = personService.getPeopleByFireStationWithAdultAndChildCount(1);

        assertEquals(countChild, result.getChildCount());
        assertEquals(countAdult, result.getAdultCount());
        verify(fireStationRepository, times(1)).getPersonsWithFireStations(1);
        assertEquals(39, personService.getAge("John", "Doe"));
        assertEquals(9, personService.getAge("Franklin", "Doe"));
        assertTrue(result.getPersons().contains(person1));
        assertTrue(result.getPersons().contains(person2));
    }

    @Test
    public void testGetListOfChildAlerts() {

        Person person1 = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                "1234567890",
                "john@doe.com"
        );

        Person person2 = new Person(
                "Franklin",
                "Doe",
                "123 Fire St",
                "New York",
                "0987654321",
                "franklin@doe.com"
        );

        MedicalRecord medicalRecord1 = new MedicalRecord(
                "John",
                "Doe",
                "05/08/1985",
                List.of(),
                List.of()
        );

        MedicalRecord medicalRecord2 = new MedicalRecord(
                "Franklin",
                "Doe",
                "07/10/2015",
                List.of(),
                List.of()
        );

        when(medicalRecordRepository.getMedicalRecordByName("John", "Doe")).thenReturn(Optional.of(medicalRecord1));
        when(medicalRecordRepository.getMedicalRecordByName("Franklin", "Doe")).thenReturn(Optional.of(medicalRecord2));
        when(personRepository.getPersonsWithAddress("123 Fire St")).thenReturn(List.of(person1, person2));

        List<ChildAlertResponseDTO> result = personService.getListOfChildAlerts("123 Fire St");

        ChildAlertResponseDTO child = result.getFirst();
        assertEquals(1, result.size());
        assertEquals("Franklin", child.getFirstName());
        assertEquals("Doe", child.getLastName());
        assertEquals(9, child.getAge());
        assertEquals(1, child.getOthersPersonsAtHome().size());
        assertEquals("John", child.getOthersPersonsAtHome().getFirst().getFirstName());
        assertEquals("Doe", child.getOthersPersonsAtHome().getFirst().getLastName());
        verify(personRepository, times(1)).getPersonsWithAddress("123 Fire St");
    }

    @Test
    public void testGetListOfChildAlertsWithoutChildren() {

        Person person1 = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                "1234567890",
                "john@doe.com"
        );

        MedicalRecord medicalRecord1 = new MedicalRecord(
                "John",
                "Doe",
                "05/08/1985",
                List.of(),
                List.of()
        );

        when(medicalRecordRepository.getMedicalRecordByName("John", "Doe")).thenReturn(Optional.of(medicalRecord1));
        when(personRepository.getPersonsWithAddress("123 Fire St")).thenReturn(List.of(person1));
        List<ChildAlertResponseDTO> result = personService.getListOfChildAlerts("123 Fire St");

        verify(personRepository, times(1)).getPersonsWithAddress("123 Fire St");
        assertTrue(result.isEmpty());
    }

    @Test
    public void testGetListOfInfoFromLastName() {

        Person person1 = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                "1234567890",
                "john@doe.com"
        );

        MedicalRecord medicalRecord1 = new MedicalRecord(
                "John",
                "Doe",
                "05/08/1985",
                List.of(),
                List.of()
        );

        when(medicalRecordRepository.getMedicalRecordByName("John", "Doe")).thenReturn(Optional.of(medicalRecord1));
        when(personRepository.getPersonsWithLastName("Doe")).thenReturn(List.of(person1));

        List<PersonInfoLastNameResponseDTO> result = personService.getListOfInfoFromLastName("Doe");

        verify(personRepository, times(1)).getPersonsWithLastName("Doe");
        assertEquals(1, result.size());
        assertEquals("Doe", result.getFirst().getLastName());
        assertEquals("john@doe.com", result.getFirst().getEmail());
        assertEquals("123 Fire St", result.getFirst().getAddress());
        assertEquals(39, result.getFirst().getAge());
        assertEquals(medicalRecord1, result.getFirst().getMedicalRecord());
    }

    @Test
    public void testGetAllEmailsFromCity() {

        Person person1 = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                "1234567890",
                "john@doe.com"
        );

        Person person2 = new Person(
                "Jane",
                "Doe",
                "123 Fire St",
                "New York",
                "0987654321",
                "jane@doe.com"
        );

        when(personRepository.getEmailsFromCity("New York"))
                .thenReturn(List.of(person1.getEmail(), person2.getEmail()));

        CommunityEmailResponseDTO result = personService.getAllEmailsFromCity("New York");

        verify(personRepository, times(1)).getEmailsFromCity("New York");
        assertEquals(2, result.getEmail().size());
        assertTrue(result.getEmail().contains("john@doe.com"));
        assertTrue(result.getEmail().contains("jane@doe.com"));
    }

    @Test
    public void testGetListOfResidents() {

        Person person1 = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                "1234567890",
                "john@doe.com"
        );

        Person person2 = new Person(
                "Jane",
                "Doe",
                "123 Fire St",
                "New York",
                "0987654321",
                "jane@doe.com"
        );

        MedicalRecord medicalRecord1 = new MedicalRecord(
                "John",
                "Doe",
                "05/08/1985",
                List.of(),
                List.of()
        );

        MedicalRecord medicalRecord2 = new MedicalRecord(
                "Jane",
                "Doe",
                "12/02/1986",
                List.of(),
                List.of()
        );

        when(medicalRecordRepository.getMedicalRecordByName("John", "Doe")).thenReturn(Optional.of(medicalRecord1));
        when(medicalRecordRepository.getMedicalRecordByName("Jane", "Doe")).thenReturn(Optional.of(medicalRecord2));
        when(personRepository.getPersonsWithAddress("123 Fire St")).thenReturn(List.of(person1, person2));

        List<PersonInfoDTO> result = personService.getListOfResidents("123 Fire St");

        verify(personRepository, times(1)).getPersonsWithAddress("123 Fire St");
        assertEquals(2, result.size());
        assertEquals("John", result.get(0).getFirstName());
        assertEquals("Doe", result.get(0).getLastName());
        assertEquals("1234567890", result.get(0).getPhoneNumber());
        assertEquals(39, result.get(0).getAge());
        assertEquals(medicalRecord1, result.get(0).getMedicalRecord());
        assertEquals("Jane", result.get(1).getFirstName());
        assertEquals("Doe", result.get(1).getLastName());
        assertEquals("0987654321", result.get(1).getPhoneNumber());
        assertEquals(38, result.get(1).getAge());
        assertEquals(medicalRecord2, result.get(1).getMedicalRecord());
    }

    @Test
    public void testPersonIsNull() {
        PersonService.PERSONS = null;

        List<Person> person = new ArrayList<>();
        person.add(new Person());

        when(safetyNetData.getPersons()).thenReturn(person);

        personService = new PersonService(
                safetyNetData,
                personRepository,
                fireStationRepository,
                medicalRecordRepository,
                dataService
        );

        assertNotNull(PersonService.PERSONS);
        assertEquals(person, PersonService.PERSONS);
    }
}