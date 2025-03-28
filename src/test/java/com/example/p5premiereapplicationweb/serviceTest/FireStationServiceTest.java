package com.example.p5premiereapplicationweb.serviceTest;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.parameter.FireStationParameter;
import com.example.p5premiereapplicationweb.model.response.PersonInfoDTO;
import com.example.p5premiereapplicationweb.model.response.PhoneAlertResponseDTO;
import com.example.p5premiereapplicationweb.model.response.StationResponseDTO;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import com.example.p5premiereapplicationweb.repository.PersonRepository;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FireStationServiceTest {

    @Mock
    private FireStationRepository fireStationRepository;

    @Mock
    private FireStationService fireStationService;

    @Mock
    private PersonService personService;

    @Mock
    private PersonRepository personRepository;

    @Mock
    private MedicalRecordService medicalRecordService;

    @BeforeEach
    public void setUp(){
        fireStationService = new FireStationService(
                fireStationRepository,
                personRepository,
                personService,
                medicalRecordService
        );
    }

    @Test
    public void getListOfPhoneNumbersTest() {
        //GIVEN

        //WHEN
        when(fireStationRepository.getPhoneNumberWithFireStations(2))
                .thenReturn(List.of("1234567890", "9876543210"));
        PhoneAlertResponseDTO result = fireStationService.getListOfPhoneNumbers(2);

        //THEN
        assertNotNull(result);
        verify(fireStationRepository, times(1)).getPhoneNumberWithFireStations(2);
        assertEquals(2, result.getPhoneNumbersList().size());
    }

    @Test
    public void addFireStationTest() {
        //GIVEN
        FireStationParameter fireStationParameter = new FireStationParameter();
        fireStationParameter.setAddress("123 Fire St");
        fireStationParameter.setStation(1);
        ArgumentCaptor<FireStation> captor = ArgumentCaptor.forClass(FireStation.class);

        //WHEN
        doNothing().when(fireStationRepository).saveFireStation(any(FireStation.class));
        fireStationService.addFireStation(fireStationParameter);

        //THEN
        verify(fireStationRepository).saveFireStation(captor.capture());
        FireStation capturedFireStation = captor.getValue();
        assertEquals("123 Fire St", capturedFireStation.getAddress());
        assertEquals(1, capturedFireStation.getStation());
    }

    @Test
    public void deleteFireStationTest() {
        FireStation fireStation = new FireStation();
        fireStation.setAddress("123 Fire St");
        fireStation.setStation(1);

        doNothing().when(fireStationRepository).deleteFireStation(anyString(), anyInt());

        fireStationService.deleteFireStation(fireStation.getAddress(), fireStation.getStation());

        verify(fireStationRepository, times(1))
                .deleteFireStation(fireStation.getAddress(), fireStation.getStation());
    }

    @Test
    public void updateFireStationTest() {
        FireStation fireStation = new FireStation();
        fireStation.setAddress("123 Fire St");
        fireStation.setStation(4);

        FireStationParameter fireStationParameter = new FireStationParameter();
        fireStationParameter.setAddress("123 Fire St");
        fireStationParameter.setStation(4);

        when(fireStationRepository.getFireWithAddress("123 Fire St")).thenReturn(fireStation);

        fireStationService.updateFireStation(fireStationParameter);

        verify(fireStationRepository, times(1)).getFireWithAddress("123 Fire St");
    }

    @Test
    public void testGetPersonsByStation() {
        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setFirstName("John");
        medicalRecord.setLastName("Doe");
        medicalRecord.setBirthdate("08/05/1996");
        medicalRecord.setMedications(List.of("Aspirin:500mg"));
        medicalRecord.setAllergies(List.of("Pollen"));

        PersonInfoDTO personInfoDTO = new PersonInfoDTO(
                "John", "Doe", "1234657890", 30, medicalRecord);

        when(fireStationRepository.getAddressByFireStation(List.of(1))).thenReturn(List.of("123 Fire St"));
        when(personService.getListOfResidents("123 Fire St")).thenReturn(List.of(personInfoDTO));

        StationResponseDTO result = fireStationService.getPersonsByStation(1);

        assertEquals(1, result.getStations());
        assertEquals("123 Fire St", result.getPersonsByAddress().getFirst().getAddress());
        verify(fireStationRepository, times(1)).getAddressByFireStation(List.of(1));
    }

    @Test
    public void testListOfHouseServedByStation() {
        List<String> addresses = List.of("123 Fire St", "321 Fire St", "123 St Fire");

        when(fireStationRepository.getAddressByFireStation(anyList())).thenReturn(addresses);

        List<StationResponseDTO> result = fireStationService.listOfHouseServedByStation(List.of(1, 2));

        assertEquals(2, result.size());
        assertTrue(result.getFirst().getPersonsByAddress().stream()
                .anyMatch(person -> person.getAddress().equals("123 Fire St")));
    }
}
