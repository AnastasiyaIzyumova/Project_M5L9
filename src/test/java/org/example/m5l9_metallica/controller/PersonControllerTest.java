package org.example.m5l9_metallica.controller;

import org.example.m5l9_metallica.dao.entity.Person;
import org.example.m5l9_metallica.service.PersonService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PersonController.class)
class PersonControllerTest {

    @MockBean
    private PersonService personService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createPerson() throws Exception {

        Person person = new Person(1L, 30, "192.168.1.1");

        when(personService.createPerson(any(Person.class))).thenReturn(person);

        mockMvc.perform(
                        post("/api/v1/person")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                            "id" : 1,
                                            "age" : 30,
                                            "ipAddress" : "192.168.1.1"
                                        }
                                        """))
                .andExpect(status().isOk())  // Проверка, что статус OK
                .andExpect(jsonPath("$.age").value(30))
                .andExpect(jsonPath("$.ipAddress").value("192.168.1.1"));
    }
}