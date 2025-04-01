package com.example.p5premiereapplicationweb.controllerTest;

import com.example.p5premiereapplicationweb.controller.FireStationController;
import com.example.p5premiereapplicationweb.model.FireStation;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.parameter.FireStationParameter;
import com.example.p5premiereapplicationweb.model.response.*;
import com.example.p5premiereapplicationweb.repository.MedicalRecordRepository;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.PersonService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FireStationController.class)
public class FireStationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FireStationService fireStationService;

    @MockBean
    private PersonService personService;

    @MockBean
    private MedicalRecordRepository medicalRecordRepository;

    @Test
    public void testGetPersonsByStation() throws Exception {
        Person person = new Person();
        person.setFirstName("John");
        person.setLastName("Smith");
        person.setAddress("123 Fire St");
        person.setCity("New York");
        person.setPhone("1234567890");
        person.setEmail("john@smith.com");

        FireStationResponseDTO fireStationResponseDTO = new FireStationResponseDTO(List.of(person), 1, 0);

        when(personService.getPeopleByFireStationWithAdultAndChildCount(1)).thenReturn(fireStationResponseDTO);
        this.mockMvc.perform(get("/firestation")
                .param("stationNumber", "1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("{ \"persons\": [" +
                        " { \"firstName\": \"John\", " +
                        "\"lastName\": \"Smith\", " +
                        "\"address\": \"123 Fire St\", " +
                        "\"city\": \"New York\", " +
                        "\"phone\": \"1234567890\", " +
                        "\"email\": \"john@smith.com\" } " +
                        "], " +
                        "\"adultCount\": 1, " +
                        "\"childCount\": 0 }"));
    }

    @Test
    public void testGetPhoneNumberByFireStation() throws Exception {
        Person person = new Person();
        person.setFirstName("John");
        person.setLastName("Smith");
        person.setAddress("123 Fire St");
        person.setCity("New York");
        person.setPhone("1234567890");
        person.setEmail("john@smith.com");

        PhoneAlertResponseDTO phoneAlertResponseDTO = new PhoneAlertResponseDTO(List.of("1234567890"));

        when(fireStationService.getListOfPhoneNumbers(1)).thenReturn(phoneAlertResponseDTO);
        this.mockMvc.perform(get("/phoneAlert")
                .param("fireStation", "1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("{ \"phoneNumbersList\": [" +
                        "\"1234567890\" " +
                        "] }"
                ));
    }

    @Test
    public void testGetHouseByStation() throws Exception {
        Person person = new Person();
        person.setFirstName("John");
        person.setLastName("Smith");
        person.setAddress("123 Fire St");
        person.setCity("New York");
        person.setPhone("1234567890");
        person.setEmail("john@smith.com");

        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setFirstName("John");
        medicalRecord.setLastName("Smith");
        medicalRecord.setBirthdate("05/08/1985");
        medicalRecord.setAllergies(List.of());
        medicalRecord.setMedications(List.of());

        when(medicalRecordRepository.getMedicalRecordByName("John", "Smith")).thenReturn(Optional.of(medicalRecord));

        List<PersonInfoDTO> personInfoDTO = Collections.singletonList(new PersonInfoDTO(
                "John",
                "Smith",
                "1234567890",
                39,
                medicalRecord
        ));

        PersonsByAddressDTO personsByAddressDTO = new PersonsByAddressDTO("123 Fire St", personInfoDTO);

        List<StationResponseDTO> stationResponseDTO =
                Collections.singletonList(new StationResponseDTO(1, List.of(personsByAddressDTO)));

        when(fireStationService.listOfHouseServedByStation(List.of(1))).thenReturn(stationResponseDTO);
        this.mockMvc.perform(get("/flood/stations")
                .param("stations", "1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("[{ " +
                        "\"stations\": 1, " +
                        "\"personsByAddress\": [ " +
                        "{ " +
                        "\"address\": \"123 Fire St\", " +
                        "\"residents\": [ " +
                        "{ " +
                        "\"firstName\": \"John\", " +
                        "\"lastName\": \"Smith\", " +
                        "\"phoneNumber\": \"1234567890\", " +
                        "\"age\": 39, " +
                        "\"medicalRecord\": { " +
                        "\"firstName\": \"John\", " +
                        "\"lastName\": \"Smith\", " +
                        "\"birthdate\": \"05/08/1985\", " +
                        "\"medications\": [], " +
                        "\"allergies\": [] " +
                        "} " +
                        "} " +
                        "] " +
                        "} " +
                        "] " +
                        "}]"
                ));
    }

    @Test
    public void testAddFireStation() throws Exception {
        FireStationParameter fireStationParameter = new FireStationParameter();
        fireStationParameter.setAddress("123 Fire St");
        fireStationParameter.setStation(4);

        doNothing().when(fireStationService).addFireStation(fireStationParameter);

        ObjectMapper objectMapper = new ObjectMapper();
        String fireStationJson = objectMapper.writeValueAsString(fireStationParameter);

        this.mockMvc.perform(post("/firestation")
                .contentType(MediaType.APPLICATION_JSON)
                .content(fireStationJson))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(content().string("FireStation ajoutée avec succès"));
    }

    @Test
    public void testDeleteFireStation() throws Exception {
        doNothing().when(fireStationService).deleteFireStation("123 Fire St", 4);

        this.mockMvc.perform(delete("/firestation")
                        .param("address", "123 Fire St")
                        .param("StationNumber", "4"))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    public void testUpdateFireStation() throws Exception {
        FireStationParameter fireStationParameter = new FireStationParameter();
        fireStationParameter.setAddress("123 Fire St");
        fireStationParameter.setStation(4);

        doNothing().when(fireStationService).updateFireStation(fireStationParameter);

        ObjectMapper objectMapper = new ObjectMapper();
        String fireStationJson = objectMapper.writeValueAsString(fireStationParameter);

        this.mockMvc.perform(patch("/firestation")
                .contentType(MediaType.APPLICATION_JSON)
                .content(fireStationJson))
                .andDo(print())
                .andExpect(status().isOk());
    }

}
