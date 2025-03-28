package com.example.p5premiereapplicationweb.controllerTest;

import com.example.p5premiereapplicationweb.controller.FireStationController;
import com.example.p5premiereapplicationweb.model.Person;
import com.example.p5premiereapplicationweb.model.response.FireStationResponseDTO;
import com.example.p5premiereapplicationweb.service.FireStationService;
import com.example.p5premiereapplicationweb.service.PersonService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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

}
