package com.example.p5premiereapplicationweb.controllerTest;

import com.example.p5premiereapplicationweb.controller.PersonController;
import com.example.p5premiereapplicationweb.model.MedicalRecord;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.parameter.PersonParameter;
import com.example.p5premiereapplicationweb.model.response.ChildAlertResponseDTO;
import com.example.p5premiereapplicationweb.model.response.CommunityEmailResponseDTO;
import com.example.p5premiereapplicationweb.model.response.FireResponseDTO;
import com.example.p5premiereapplicationweb.model.response.PersonInfoLastNameResponseDTO;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.example.p5premiereapplicationweb.service.PersonService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = PersonController.class)
public class PersonControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PersonService personService;

    @MockBean
    private MedicalRecordService medicalRecordService;

    @MockBean
    private FireStationService fireStationService;

    @Test
    public void testAddPerson() throws Exception {

        PersonParameter personParameter = new PersonParameter();
        personParameter.setFirstName("John");
        personParameter.setLastName("Doe");
        personParameter.setCity("New York");
        personParameter.setZip(9875462);
        personParameter.setPhone("1234567890");
        personParameter.setEmail("john.doe@gmail.com");

        doNothing().when(personService).addPerson(personParameter);

        ObjectMapper objectMapper = new ObjectMapper();
        String personJson = objectMapper.writeValueAsString(personParameter);

        this.mockMvc.perform(post("/person")
                .contentType(MediaType.APPLICATION_JSON)
                .content(personJson))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(content().string("Personne ajoutée avec succès"));
    }

    @Test
    public void testDeletePerson() throws Exception {

        doNothing().when(personService).deletePerson("John", "Doe");

        this.mockMvc.perform(delete("/person")
                        .param("firstName", "John")
                        .param("lastName", "Doe"))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    public void testUpdatePerson() throws Exception {

        PersonParameter personParameter = new PersonParameter();
        personParameter.setFirstName("John");
        personParameter.setLastName("Doe");
        personParameter.setCity("New York");
        personParameter.setZip(9875462);
        personParameter.setPhone("1234567890");
        personParameter.setEmail("john.doe@gmail.com");

        doNothing().when(personService).updatePerson(personParameter);

        ObjectMapper objectMapper = new ObjectMapper();
        String personJson = objectMapper.writeValueAsString(personParameter);

        this.mockMvc.perform(patch("/person")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(personJson))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    public void testGetPersonInfoLastName() throws Exception {

        MedicalRecord medicalRecord = new MedicalRecord(
                "John",
                "Doe",
                "05/08/1985",
                List.of(),
                List.of()
        );

        PersonInfoLastNameResponseDTO personInfoLastNameResponseDTO = new PersonInfoLastNameResponseDTO(
                "Doe",
                "123 Fire St",
                39,
                "john.doe@gmail.com",
                medicalRecord
        );

        when(personService.getListOfInfoFromLastName("Doe"))
                .thenReturn(Collections.singletonList(personInfoLastNameResponseDTO));

        this.mockMvc.perform(get("/personInfolastName=Doe"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("[{ " +
                        "\"lastName\": \"Doe\", " +
                        "\"address\": \"123 Fire St\", " +
                        "\"age\": 39, " +
                        "\"email\": \"john.doe@gmail.com\", " +
                        "\"medicalRecord\": { " +
                        "\"firstName\": \"John\", " +
                        "\"lastName\": \"Doe\", " +
                        "\"birthdate\": \"05/08/1985\", " +
                        "\"medications\": [], " +
                        "\"allergies\": [] " +
                        "} " +
                        "}]"));
    }

    @Test
    public void testGetChildByAddress() throws Exception {

        Person person = new Person(
                "John",
                "Doe",
                "123 Fire St",
                "New York",
                9875462,
                "1234567890",
                "john.doe@gmail.com"
        );

        ChildAlertResponseDTO childAlertResponseDTO = new ChildAlertResponseDTO(
                "Julien",
                "Doe",
                9,
                List.of(person)
        );

        when(personService.getListOfChildAlerts("123 Fire St"))
                .thenReturn(Collections.singletonList(childAlertResponseDTO));

        this.mockMvc.perform(get("/childAlert")
                        .param("address", "123 Fire St"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("""
            [
                {
                    "firstName": "Julien",
                    "lastName": "Doe",
                    "age": 9,
                    "othersPersonsAtHome": [
                        {
                            "firstName": "John",
                            "lastName": "Doe",
                            "address": "123 Fire St",
                            "city": "New York",
                            "zip": 9875462,
                            "phone": "1234567890",
                            "email": "john.doe@gmail.com"
                        }
                    ]
                }
            ]
        """));
    }

    @Test
    public void testGetCommunityEmail() throws Exception {

        CommunityEmailResponseDTO communityEmailResponseDTO = new CommunityEmailResponseDTO(List.of(
                "john.doe@gmail.com",
                "jane.doe@gmail.com",
                "julien.doe@gmail.com")
        );

        when(personService.getAllEmailsFromCity("New York")).thenReturn(communityEmailResponseDTO);

        this.mockMvc.perform(get("/communityEmail")
                        .param("city", "New York"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("""
            {
                "email": [
                    "john.doe@gmail.com",
                    "jane.doe@gmail.com",
                    "julien.doe@gmail.com"
                ]
            }
        """));
    }

    @Test
    public void testGetPersonsInformationsByAddress() throws Exception {

        MedicalRecord medicalRecord = new MedicalRecord(
                "John",
                "Doe",
                "05/08/1985",
                List.of(),
                List.of()
        );

        FireResponseDTO fireResponseDTO = new FireResponseDTO(
                "John",
                "Doe",
                "1234567890",
                39,
                2,
                medicalRecord
        );

        when(personService.getPersonsAndInformationsForAddress("123 Fire St"))
                .thenReturn(Collections.singletonList(fireResponseDTO));

        this.mockMvc.perform(get("/fire")
                .param("address", "123 Fire St"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json("""
            [
                {
                    "firstName": "John",
                    "lastName": "Doe",
                    "phone": "1234567890",
                    "age": 39,
                    "fireStationNumber": 2,
                    "medicalRecord": {
                        "firstName": "John",
                        "lastName": "Doe",
                        "birthdate": "05/08/1985",
                        "medications": [],
                        "allergies": []
                    }
                }
            ]
        """));
    }
}
