package com.example.p5premiereapplicationweb.serviceTest;

import com.example.p5premiereapplicationweb.model.JsonReader;
import com.example.p5premiereapplicationweb.model.SafetyNetData;
import com.example.p5premiereapplicationweb.service.DataService;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

public class DataServiceTest {

    @Mock
    private JsonReader jsonReader;

    @Mock
    private SafetyNetData safetyNetData;

    @Mock
    private PersonService personService;

    @Mock
    private FireStationService fireStationService;

    @Mock
    private MedicalRecordService medicalRecordService;

    private DataService dataService;

    @BeforeEach
    public void setUp() throws Exception {
        MockitoAnnotations.openMocks(this);
        dataService = new DataService();
    }

    @Test
    public void testInitData() throws Exception {
        SafetyNetData safetyNetData = new SafetyNetData();
        safetyNetData.setPersons(new ArrayList<>());
        safetyNetData.setMedicalRecords(new ArrayList<>());
        safetyNetData.setFireStations(new ArrayList<>());

        when(jsonReader.read()).thenReturn(safetyNetData);

        dataService.initData();

        assertNotNull(PersonService.PERSONS);
        assertNotNull(MedicalRecordService.MEDICAL_RECORDS);
        assertNotNull(FireStationService.FIRE_STATIONS);
    }
}
