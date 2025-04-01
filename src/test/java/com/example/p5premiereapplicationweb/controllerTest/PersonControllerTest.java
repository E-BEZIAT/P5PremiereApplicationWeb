package com.example.p5premiereapplicationweb.controllerTest;

import com.example.p5premiereapplicationweb.controller.PersonController;
import com.example.p5premiereapplicationweb.model.parameter.PersonParameter;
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

import static org.mockito.Mockito.doNothing;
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
}
