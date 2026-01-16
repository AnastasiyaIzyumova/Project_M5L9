package org.example.m5l9_metallica.controller;

import org.example.m5l9_metallica.dao.entity.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class PersonControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createPerson() throws Exception {

        Person person = new Person(1L, 30, "192.168.1.1");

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
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.age").value(30))
                .andExpect(jsonPath("$.ipAddress").value("192.168.1.1")
                );
    }
}
