package com.example.p5premiereapplicationweb.controllerTest;

import com.example.p5premiereapplicationweb.controller.MedicalRecordController;
import com.example.p5premiereapplicationweb.model.parameter.MedicalRecordParameter;
import com.example.p5premiereapplicationweb.service.MedicalRecordService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = MedicalRecordController.class)
public class MedicalRecordControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MedicalRecordService medicalRecordService;

    @Test
    public void testAddMedicalRecord() throws Exception {

        MedicalRecordParameter medicalRecordParameter = new MedicalRecordParameter();
        medicalRecordParameter.setFirstName("John");
        medicalRecordParameter.setLastName("Doe");
        medicalRecordParameter.setBirthdate("05/05/1985");
        medicalRecordParameter.setMedications(List.of());
        medicalRecordParameter.setAllergies(List.of());

        doNothing().when(medicalRecordService).addMedicalRecord(medicalRecordParameter);

        ObjectMapper objectMapper = new ObjectMapper();
        String medicalRecordJson = objectMapper.writeValueAsString(medicalRecordParameter);

        this.mockMvc.perform(post("/medicalRecord")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(medicalRecordJson))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(content().string("Medical Record ajoutée avec succès"));
    }

    @Test
    public void testDeleteMedicalRecord() throws Exception {

        doNothing().when(medicalRecordService).deleteMedicalRecord("John", "Doe");

        this.mockMvc.perform(delete("/medicalRecord")
                .param("firstName", "John")
                .param("lastName", "Doe"))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    public void testUpdateMedicalRecord() throws Exception {

        MedicalRecordParameter medicalRecordParameter = new MedicalRecordParameter();
        medicalRecordParameter.setFirstName("John");
        medicalRecordParameter.setLastName("Doe");
        medicalRecordParameter.setBirthdate("05/05/1985");
        medicalRecordParameter.setMedications(List.of());
        medicalRecordParameter.setAllergies(List.of());

        doNothing().when(medicalRecordService).updateMedicalRecord(medicalRecordParameter);

        ObjectMapper objectMapper = new ObjectMapper();
        String medicalRecordJson = objectMapper.writeValueAsString(medicalRecordParameter);

        this.mockMvc.perform(patch("/medicalRecord")
                .contentType(MediaType.APPLICATION_JSON)
                .content(medicalRecordJson))
                .andDo(print())
                .andExpect(status().isOk());
    }
}
