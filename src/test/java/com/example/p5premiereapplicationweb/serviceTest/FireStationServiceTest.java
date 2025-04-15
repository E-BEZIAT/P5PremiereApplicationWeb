package com.example.p5premiereapplicationweb.serviceTest;

import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.model.parameter.FireStationParameter;
import com.example.p5premiereapplicationweb.model.response.PersonInfoDTO;
import com.example.p5premiereapplicationweb.model.response.PhoneAlertResponseDTO;
import com.example.p5premiereapplicationweb.model.response.StationResponseDTO;
import com.example.p5premiereapplicationweb.repository.FireStationRepository;
import com.example.p5premiereapplicationweb.service.DataService;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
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
    private SafetyNetData safetyNetData;

    @Mock
    private DataService dataService;

    @BeforeEach
    public void setUp(){

        fireStationService = new FireStationService(
                safetyNetData,
                fireStationRepository,
                personService,
                dataService
        );
    }

    @Test
    public void getListOfPhoneNumbersTest() {

        when(fireStationRepository.getPhoneNumberWithFireStations(2))
                .thenReturn(List.of("1234567890", "9876543210"));
        PhoneAlertResponseDTO result = fireStationService.getListOfPhoneNumbers(2);

        assertNotNull(result);
        verify(fireStationRepository, times(1)).getPhoneNumberWithFireStations(2);
        assertEquals(2, result.getPhoneNumbersList().size());
        assertEquals("1234567890", result.getPhoneNumbersList().get(0));
        assertEquals("9876543210", result.getPhoneNumbersList().get(1));
    }

    @Test
    public void addFireStationTest() {

        FireStationParameter fireStationParameter = new FireStationParameter();
        fireStationParameter.setAddress("123 Fire St");
        fireStationParameter.setStation(1);

        doNothing().when(fireStationRepository).saveFireStation(any(FireStation.class));
        fireStationService.addFireStation(fireStationParameter);

        verify(fireStationRepository, times(1))
                .saveFireStation(new FireStation("123 Fire St", 1));
        verify(dataService, times(1)).writeData();
    }

    @Test
    public void deleteFireStationTest() {

        FireStation fireStation = new FireStation("123 Fire St", 1);

        doNothing().when(fireStationRepository).deleteFireStation(anyString(), anyInt());

        fireStationService.deleteFireStation(fireStation.getAddress(), fireStation.getStation());

        verify(fireStationRepository, times(1))
                .deleteFireStation(fireStation.getAddress(), fireStation.getStation());
        verify(dataService, times(1)).writeData();
    }

    @Test
    public void updateFireStationTest() {

        FireStation fireStation = new FireStation("123 Fire St", 4);

        FireStationParameter fireStationParameter = new FireStationParameter();
        fireStationParameter.setAddress("123 Fire St");
        fireStationParameter.setStation(4);

        when(fireStationRepository.getFireWithAddress("123 Fire St")).thenReturn(fireStation);

        fireStationService.updateFireStation(fireStationParameter);

        verify(fireStationRepository, times(1)).getFireWithAddress("123 Fire St");
        verify(dataService, times(1)).writeData();
    }

    @Test
    public void testGetPersonsByStation() {

        MedicalRecord medicalRecord = new MedicalRecord(
                "John",
                "Doe",
                "08/05/1996",
                List.of("tradoxidine:400mg"),
                List.of("illisoxian")
        );

        PersonInfoDTO personInfoDTO = new PersonInfoDTO(
                "John",
                "Doe",
                "1234657890",
                30,
                medicalRecord
        );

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

    @Test
    public void testFireStationIsNull() {
        FireStationService.FIRE_STATIONS = null;

        List<FireStation> fireStation = new ArrayList<>();
        fireStation.add(new FireStation());

        when(safetyNetData.getFireStations()).thenReturn(fireStation);

        fireStationService = new FireStationService(safetyNetData, fireStationRepository, personService, dataService);

        assertNotNull(FireStationService.FIRE_STATIONS);
        assertEquals(fireStation, FireStationService.FIRE_STATIONS);
    }
}
